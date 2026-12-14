package eStores;

import java.util.ArrayList;
import java.util.List;

public class Users {
    private List<User> users;

    public Users() {
        users = new ArrayList<>();
    }

    public void save(User user){
        users.add(user);
    }

    public User findByUserName(String userName){
        for (User user : users) {
            if (user.getName().equals(userName)){
                return user;
            }
        }
        return null;
    }

}
