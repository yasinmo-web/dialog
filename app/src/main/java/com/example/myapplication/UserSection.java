package com.example.dialogs;

import java.util.List;

public class UserGroup {

    private final String groupName;
    private final List<User> users;

    public UserGroup(String groupName, List<User> users) {
        this.groupName = groupName;
        this.users = users;
    }

    public String getGroupName() {
        return groupName;
    }

    public List<User> getUsers() {
        return users;
    }
}
