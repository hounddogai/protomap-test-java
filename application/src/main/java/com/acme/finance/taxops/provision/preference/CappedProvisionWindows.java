package com.acme.finance.taxops.provision.preference;

import java.util.ArrayList;

public final class CappedProvisionWindows {
    private CappedProvisionWindows() {}

    /** Starts a capped provision window in status proposed. */
    public static CappedProvisionWindow newCappedProvisionWindow(String code, String title) {
        return new CappedProvisionWindow(
                code,
                title,
                "",
                0,
                false,
                0,
                0,
                0,
                new ArrayList<>(),
                CappedProvisionWindowStatus.PROPOSED);
    }
}
