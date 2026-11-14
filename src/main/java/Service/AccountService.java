package Service;

import DAO.AccountDAO;
import Model.Account;
import java.sql.SQLException;

public class AccountService {
  AccountDAO accountDAO = new AccountDAO();
  
  public Account registerAccount(Account account) {

    if(account == null) {
      return null;
    }
    if(account.username == null || account.username.trim().isEmpty()) {
      return null;
    }
    if(account.password == null || account.password.length() < 4) {
      return null;
    }

    try {
      Account existingAccount = accountDAO.getAccountByUsername(account.username);
        
      if(existingAccount != null) {
        return null;
      }
      return accountDAO.insertAccount(account);
    } catch (SQLException e) {
      e.printStackTrace();
      return null;
    }
  }

  public Account loginAccount(Account account) {
    if (account == null || account.username == null || account.password == null) {
      return null;
    }

    try {
      return accountDAO.getAccountByUsernameAndPassword(account.username, account.password);
    } catch(SQLException e) {
      e.printStackTrace();
      return null;
    }
  }
}
