package com.acme.finance.leasing.renewal.assignment;

public final class RenewalRollups {
    private RenewalRollups() {}

    /** Starts a renewal rollup in status open. */
    public static RenewalRollup newRenewalRollup(String code, String name) {
        return new RenewalRollup(code, name, 0, false, 0, 0.0, "", "", 0, 0.0, 0.0, RenewalRollupStatus.OPEN);
    }
}
