package com.acme.finance.taxops.provision.profile;

public final class GlobalProvisionWindows {
    private GlobalProvisionWindows() {}

    /** Starts a global provision window in status new. */
    public static GlobalProvisionWindow newGlobalProvisionWindow(String code, String name) {
        return new GlobalProvisionWindow(code, name, "", false, 0.0, false, GlobalProvisionWindowStatus.NEW);
    }
}
