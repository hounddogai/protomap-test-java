package com.acme.finance.fpna.variance.metric;

public final class VarianceTiers {
    private VarianceTiers() {}

    /** Starts a variance tier in status proposed. */
    public static VarianceTier newVarianceTier(String code, String name) {
        return new VarianceTier(code, name, "", "", "", 0, "", 0.0, 0, "", 0.0, VarianceTierStatus.PROPOSED);
    }
}
