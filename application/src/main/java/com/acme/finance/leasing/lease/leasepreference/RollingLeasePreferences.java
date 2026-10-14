package com.acme.finance.leasing.lease.leasepreference;

import java.util.HashMap;

public final class RollingLeasePreferences {
    private RollingLeasePreferences() {}

    /** Starts a rolling lease preference in status draft. */
    public static RollingLeasePreference newRollingLeasePreference(String code, String title) {
        return new RollingLeasePreference(
                code,
                title,
                0,
                "",
                0.0,
                0.0,
                0,
                new HashMap<>(),
                "",
                0.0,
                RollingLeasePreferenceStatus.DRAFT);
    }
}
