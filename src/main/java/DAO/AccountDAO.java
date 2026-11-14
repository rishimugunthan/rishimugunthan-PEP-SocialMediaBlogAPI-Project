package DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import Model.Account;
import Util.ConnectionUtil;

public class AccountDAO {
  
  public Account insertAccount(Account account) throws SQLException {
    
    Connection connection = ConnectionUtil.getConnection();
    String sql = "INSERT INTO account (username, password) VALUES (?, ?)";

    PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

    ps.setString(1, account.username);
    ps.setString(2, account.password);

    ps.executeUpdate();

    ResultSet rs = ps.getGeneratedKeys();

    if(rs.next()) {
      account.account_id = rs.getInt(1);
      return account;
    }
    return null;
  }

  public Account getAccountByUsername(String username) throws SQLException {
    Connection connection = ConnectionUtil.getConnection();

    String sql = "SELECT * FROM account WHERE username = ?";

    PreparedStatement ps = connection.prepareStatement(sql);
    ps.setString(1, username);
    ResultSet rs = ps.executeQuery();

    if(rs.next()) {
      return new Account(
        rs.getInt("account_id"),
        rs.getString("username"),
        rs.getString("password")
      );
    }
    return null;
  }

  public Account getAccountByUsernameAndPassword(
    String username, String password) throws SQLException {
      Connection connection = ConnectionUtil.getConnection();

      String sql = "SELECT * FROM account WHERE username = ? AND password = ?";
      
      PreparedStatement ps = connection.prepareStatement(sql);
      ps.setString(1, username);
      ps.setString(2, password);

      ResultSet rs = ps.executeQuery();

      if(rs.next()) {
        return new Account(
          rs.getInt("account_id"),
          rs.getString("username"),
          rs.getString("password")
        );
      }
      return null;
    }

    public Account getAccountById(int account_id) throws SQLException {
      Connection connection = ConnectionUtil.getConnection();
      String sql = "SELECT * FROM account WHERE account_id = ?";

      try(PreparedStatement ps = connection.prepareStatement(sql)) {
        ps.setInt(1, account_id);

        try(ResultSet rs = ps.executeQuery()) {

          if(rs.next()) {
            return new Account(
              rs.getInt("account_id"),
              rs.getString("username"),
              rs.getString("password")
            );
          }
        }
      }
      return null;
    }
}
