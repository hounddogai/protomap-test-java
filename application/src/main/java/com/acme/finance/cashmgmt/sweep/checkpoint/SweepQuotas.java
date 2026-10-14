package com.acme.finance.cashmgmt.sweep.checkpoint;

public final class SweepQuotas {
    private SweepQuotas() {}

    /** Starts a sweep quota in status new. */
    public static SweepQuota newSweepQuota(String code, String label) {
        return new SweepQuota(code, label, 0, 0.0, "", "", 0.0, 0, 0.0, false, SweepQuotaStatus.NEW);
    }
}
