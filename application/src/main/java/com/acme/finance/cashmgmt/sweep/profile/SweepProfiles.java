package com.acme.finance.cashmgmt.sweep.profile;

import java.util.HashMap;

public final class SweepProfiles {
    private SweepProfiles() {}

    /** Starts a sweep profile in status draft. */
    public static SweepProfile newSweepProfile(String code, String label) {
        return new SweepProfile(code, label, 0.0, new HashMap<>(), 0, "", SweepProfileStatus.DRAFT);
    }
}
