package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;

public final class RenewalWindows {
    private RenewalWindows() {}

    /** Starts a renewal window in status idle. */
    public static RenewalWindow newRenewalWindow(String code, String name) {
        return new RenewalWindow(code, name, 0, 0.0, new ArrayList<>(), RenewalWindowStatus.IDLE);
    }
}
