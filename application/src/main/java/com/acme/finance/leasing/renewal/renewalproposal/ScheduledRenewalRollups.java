package com.acme.finance.leasing.renewal.renewalproposal;

public final class ScheduledRenewalRollups {
    private ScheduledRenewalRollups() {}

    /** Starts a scheduled renewal rollup in status proposed. */
    public static ScheduledRenewalRollup newScheduledRenewalRollup(String code, String label) {
        return new ScheduledRenewalRollup(code, label, 0, "", 0, 0.0, 0, "", ScheduledRenewalRollupStatus.PROPOSED);
    }
}
