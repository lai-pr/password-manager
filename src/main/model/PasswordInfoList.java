package model;

import java.util.ArrayList;

// Represents a list of all user's PasswordInfo
public class PasswordInfoList extends PasswordInfo {

    protected ArrayList<PasswordInfo> passwordInfoList;

    // EFFECTS: Instantiates passwordInfoList as an empty array list and calls the constructor of the super class
    public PasswordInfoList() {
        super();
        passwordInfoList = new ArrayList<>();
    }

    // REQUIRES: passwordInfo is not a null object
    // MODIFIES: this
    // Adds the given passwordInfo into the array list passwordInfoList
    public void addPasswordInfo(PasswordInfo passwordInfo) {
        passwordInfoList.add(passwordInfo);
    }

    // REQUIRES: indexOfPasswordInfo >=0 and < passwordInfoList.size() and
    // passwordInfo is not a null object
    // MODIFIES: this
    // EFFECTS: Replaces the element at indexOfPasswordInfo index of passwordInfoList with passwordInfo
    public void editPasswordInfo(int indexOfPasswordInfo, PasswordInfo passwordInfo) {
        passwordInfoList.set(indexOfPasswordInfo, passwordInfo);
    }


    // REQUIRES: indexOfPasswordInfo >= 0 and < passwordInfoList.size()
    // MODIFIES: this
    // EFFECTS: removes the element at indexOfPasswordInfo index of passwordInfoLIst
    public void removePasswordInfo(int indexOfPasswordInfo) {
        passwordInfoList.remove(indexOfPasswordInfo);
    }

    // REQUIRES:
    // EFFECTS: Returns the index of the element that stores the password information for the given website
    // returns -1 if no such element exists
    public int getIndexOfPasswordInfo(String website) {
        for (int i = 0; i < passwordInfoList.size(); i++) {
            if (passwordInfoList.get(i).getWebsiteName().equalsIgnoreCase(website)) {
                return i;
            }
        }
        return -1;
    }

    // EFFECTS: Returns the size of the passwordInfoList
    public int size() {
        return passwordInfoList.size();
    }

    // EFFECTS: Returns the element at given index of passwordInfoLIst
    public PasswordInfo get(int index) {
        return passwordInfoList.get(index);
    }


}
