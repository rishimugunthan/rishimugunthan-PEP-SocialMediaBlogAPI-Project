package Service;

import DAO.MessageDAO;
import DAO.AccountDAO;
import Model.Message;
import Model.Account;

import java.sql.SQLException;
import java.util.List;

public class MessageService {
  MessageDAO messageDAO = new MessageDAO();
  AccountDAO accountDAO = new AccountDAO();

  public Message createMessage(Message message) {
    if(message == null) {
      return null;
    }
    if(message.message_text == null || message.message_text.trim().isEmpty() || message.message_text.length() > 255) {
      return null;
    }

    try {
      Account account = accountDAO.getAccountById(message.posted_by);

      if(account == null) {
        return null;
      }
      return messageDAO.createMessage(message);
    } catch(SQLException e) {
      e.printStackTrace();
      return null;
    }
  }

  public List<Message> getAllMessages() {
    try {
      return messageDAO.getAllMessages();
    } catch (SQLException e) {
      e.printStackTrace();
      return null;
    }
  }

  public Message getMessageById(int message_id) {
    try {
      return messageDAO.getMessageById(message_id);
    } catch(SQLException e) {
      e.printStackTrace();
      return null;
    }
  }
  public Message deleteMessage(int message_id) {
    try {
      return messageDAO.deletMessage(message_id);
    } catch(SQLException e) {
      e.printStackTrace();
      return null;
    }
  }

  public Message updateMessageText(
    int message_id, String message_text) {

      if(message_text == null || 
         message_text.trim().isEmpty() ||
         message_text.length() > 255) {
          return null;
         }
         try{
          return messageDAO.updateMessageText(message_id, message_text);
         } catch(SQLException e) {
          e.printStackTrace();
          return null;
         }
    }

    public List<Message> getMessagesByUser(int account_id) {
      try{
        return messageDAO.getMessagesByUser(account_id);
      } catch(SQLException e) {
        e.printStackTrace();
        return null;
      }
    }
}
