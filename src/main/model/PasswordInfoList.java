package model;

import java.util.ArrayList;

// Represents a list of all user's PasswordInfo
public class PasswordInfoList extends PasswordInfo {

    protected ArrayList<PasswordInfo> passwordInfoList;

    public PasswordInfoList() {
        super();
        passwordInfoList = new ArrayList<PasswordInfo>();
    }

    public void addPasswordInfo(PasswordInfo passwordInfo) {
        passwordInfoList.add(passwordInfo);
    }


    public void editPasswordInfo(int indexOfPasswordInfo, PasswordInfo passwordInfo) {
        passwordInfoList.set(indexOfPasswordInfo, passwordInfo);
    }

    public void removePasswordInfo(int indexOfPasswordInfo) {
        passwordInfoList.remove(indexOfPasswordInfo);
    }

    public int getIndexOfPasswordInfo(String website) {
        for (int i = 0; i < passwordInfoList.size(); i++) {
            if (passwordInfoList.get(i).getWebsiteName().equalsIgnoreCase(website)) {
                return i;
            }
        }
        return -1;
    }


}
