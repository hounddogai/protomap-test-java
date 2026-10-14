package com.acme.finance.fpna.variance.cycle;

public final class VarianceRollups {
    private VarianceRollups() {}

    /** Starts a variance rollup in status new. */
    public static VarianceRollup newVarianceRollup(String code, String label) {
        return new VarianceRollup(code, label, "", 0, false, 0.0, "", 0, 0, "", 0, VarianceRollupStatus.NEW);
    }
}
