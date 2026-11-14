package Controller;

import io.javalin.Javalin;
import io.javalin.http.Context;
import Model.Account;
import Model.Message;
import Service.AccountService;
import Service.MessageService;
import java.util.List;

/**
 * TODO: You will need to write your own endpoints and handlers for your controller. The endpoints you will need can be
 * found in readme.md as well as the test cases. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
public class SocialMediaController {
   
    AccountService accountService = new AccountService();
    MessageService messageService = new MessageService();

    public Javalin startAPI() {
        Javalin app = Javalin.create();

        app.post("/register",ctx -> {
            Account account = ctx.bodyAsClass(Account.class);

            Account registeredAccount = accountService.registerAccount(account);

            if(registeredAccount != null) {
                ctx.status(200);
                ctx.json(registeredAccount);
            } else {
                ctx.status(400);
                ctx.result("");
            }
        });

        app.post("/login", ctx -> {
            Account account = ctx.bodyAsClass(Account.class);

            Account loggedInAccount = accountService.loginAccount(account);

            if(loggedInAccount != null) {
                ctx.status(200);
                ctx.json(loggedInAccount);
            } else {
                ctx.status(401);
                ctx.result("");
            }
        });

        app.post("/messages", ctx -> {
            Message message = ctx.bodyAsClass(Message.class);

            Message createdMessage = messageService.createMessage(message);

            if(createdMessage != null) {
                ctx.status(200);
                ctx.json(createdMessage);
            } else {
                ctx.status(400);
                ctx.result("");
            }
        });

        app.get("/messages", ctx -> {
            List<Message> messages = messageService.getAllMessages();

            ctx.status(200);
            ctx.json(messages);
        });

        app.get("/message/{message_id}", ctx -> {
            int message_id = Integer.parseInt(ctx.pathParam("message_id"));

            Message message = messageService.getMessageById(message_id);

            ctx.status(200);

            if(message != null) {
                ctx.json(message);
            } else {
                
            }
        });
    }

}