package com.acme.finance.leasing.renewal.summary;

public final class LegacyRenewalCycles {
    private LegacyRenewalCycles() {}

    /** Starts a legacy renewal cycle in status draft. */
    public static LegacyRenewalCycle newLegacyRenewalCycle(String code, String label) {
        return new LegacyRenewalCycle(code, label, 0, 0, 0, LegacyRenewalCycleStatus.DRAFT);
    }
}
