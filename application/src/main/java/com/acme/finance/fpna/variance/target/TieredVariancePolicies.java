package com.acme.finance.fpna.variance.target;

public final class TieredVariancePolicies {
    private TieredVariancePolicies() {}

    /** Starts a tiered variance policy in status open. */
    public static TieredVariancePolicy newTieredVariancePolicy(String code, String label) {
        return new TieredVariancePolicy(code, label, 0.0, 0, 0, 0.0, "", "", TieredVariancePolicyStatus.OPEN);
    }
}
