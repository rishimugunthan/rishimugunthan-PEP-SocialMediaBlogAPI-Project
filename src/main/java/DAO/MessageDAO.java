package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Model.Message;
import Util.ConnectionUtil;

public class MessageDAO {
  public Message createMessage(Message message) throws SQLException{
    Connection connection = ConnectionUtil.getConnection();

    String sql = "INSERT INTO message (posted_by, message_text, time_posted_epoch) VALUES (?, ?, ?)";

    try(PreparedStatement ps = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
      ps.setInt(1, message.posted_by);
      ps.setString(2, message.message_text);
      ps.setLong(3, message.time_posted_epoch);

      ps.executeUpdate();

      try (ResultSet rs = ps.getGeneratedKeys()) {
        if(rs.next()) {
          message.message_id = rs.getInt(1);
          return message;
        }
      }
    }
    return null;
  }

  public List<Message> getAllMessages() throws SQLException {
    
    List<Message> messages = new ArrayList<>();
    
    Connection connection = ConnectionUtil.getConnection();
    
    String sql = "SELECT * FROM message";
    
    try(PreparedStatement ps = connection.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

      while(rs.next()) {
        Message message = new Message(
          rs.getInt("message_id"),
          rs.getInt("posted_by"),
          rs.getString("message_text"),
          rs.getLong("time_posted_epoch")
        );
        messages.add(message);
      }
    }
    return messages;
  }

  public Message getMessageById(int message_id) throws SQLException {
    Connection connection = ConnectionUtil.getConnection();

    String sql = "SELECT * FROM message WHERE message_id = ?";

    try(PreparedStatement ps = connection.prepareStatement(sql)) {
      ps.setInt(1, message_id);

      try(ResultSet rs = ps.executeQuery()) {
        if(rs.next()) {
          return new Message(
            rs.getInt("message_id"),
            rs.getInt("posted_by"),
            rs.getString("message_text"),
            rs.getLong("time_posted_epoch")
          );
        }
      }
    }
    return null;
  }

  public Message deletMessage(int message_id) throws SQLException{
    Message message = getMessageById(message_id);

    if(message == null) {
      return null;
    }
    Connection connection = ConnectionUtil.getConnection();

    String sql = "DELETE FROM message WHERE message_id = ?";
    
    try(PreparedStatement ps = connection.prepareStatement(sql)) {
      ps.setInt(1, message_id);
      ps.executeUpdate();
    }
    return message;
  }

  public Message updateMessageText(int message_id, String message_text) throws SQLException {
    Message existingMessage = getMessageById(message_id);

    if(existingMessage == null) {
      return null;
    }

    Connection connection = ConnectionUtil.getConnection();

    String sql = "UPDATE message SET message_text = ? WHERE message_id = ?";
    
    try(PreparedStatement ps = connection.prepareStatement(sql)) {
      ps.setString(1, message_text);
      ps.setInt(2, message_id);
      
      ps.executeUpdate();
    }
    return new Message(
      existingMessage.message_id,
      existingMessage.posted_by,
      message_text,
      existingMessage.time_posted_epoch
    );
  }

  public List<Message> getMessagesByUser(int account_id) throws SQLException {
    List<Message> messages = new ArrayList<>();
    Connection connection = ConnectionUtil.getConnection();

    String sql = "SELECT * FROM message WHERE posted_by = ?";

    try(PreparedStatement ps = connection.prepareStatement(sql)) {
      ps.setInt(1, account_id);

      try(ResultSet rs = ps.executeQuery()) {
        while(rs.next()) {
          Message message = new Message(
            rs.getInt("message_id"),
            rs.getInt("posted_by"),
            rs.getString("message_text"),
            rs.getLong("time_posted_epoch")
          );
        messages.add(message);
        }
      }
    }
    return messages;
  }
}
