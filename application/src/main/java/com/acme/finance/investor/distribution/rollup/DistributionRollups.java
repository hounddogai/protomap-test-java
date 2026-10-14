package com.acme.finance.investor.distribution.rollup;

public final class DistributionRollups {
    private DistributionRollups() {}

    /** Starts a distribution rollup in status planned. */
    public static DistributionRollup newDistributionRollup(String code, String label) {
        return new DistributionRollup(code, label, 0.0, 0, "", 0, 0.0, false, 0, 0, DistributionRollupStatus.PLANNED);
    }
}
