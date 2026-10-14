package com.acme.finance.cashmgmt.sweep.rollup;

public final class SweepRollups {
    private SweepRollups() {}

    /** Starts a sweep rollup in status new. */
    public static SweepRollup newSweepRollup(String code, String label) {
        return new SweepRollup(code, label, "", 0.0, "", 0.0, 0.0, "", "", "", SweepRollupStatus.NEW);
    }
}
