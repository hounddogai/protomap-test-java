package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;

public final class PendingLeaseOverrides {
    private PendingLeaseOverrides() {}

    /** Starts a pending lease override in status proposed. */
    public static PendingLeaseOverride newPendingLeaseOverride(String code, String title) {
        return new PendingLeaseOverride(code, title, "", new ArrayList<>(), 0.0, PendingLeaseOverrideStatus.PROPOSED);
    }
}
