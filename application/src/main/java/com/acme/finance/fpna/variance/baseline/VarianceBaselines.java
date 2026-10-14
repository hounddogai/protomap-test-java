package com.acme.finance.fpna.variance.baseline;

public final class VarianceBaselines {
    private VarianceBaselines() {}

    /** Starts a variance baseline in status requested. */
    public static VarianceBaseline newVarianceBaseline(String code, String label) {
        return new VarianceBaseline(code, label, 0.0, false, 0.0, 0, VarianceBaselineStatus.REQUESTED);
    }
}
