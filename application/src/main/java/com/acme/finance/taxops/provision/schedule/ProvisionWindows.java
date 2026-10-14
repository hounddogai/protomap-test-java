package com.acme.finance.taxops.provision.schedule;

public final class ProvisionWindows {
    private ProvisionWindows() {}

    /** Starts a provision window in status requested. */
    public static ProvisionWindow newProvisionWindow(String code, String title) {
        return new ProvisionWindow(code, title, "", 0.0, "", 0.0, 0, "", 0, ProvisionWindowStatus.REQUESTED);
    }
}
