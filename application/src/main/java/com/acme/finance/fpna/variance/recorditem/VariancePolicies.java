package com.acme.finance.fpna.variance.recorditem;

public final class VariancePolicies {
    private VariancePolicies() {}

    /** Starts a variance policy in status open. */
    public static VariancePolicy newVariancePolicy(String code, String label) {
        return new VariancePolicy(code, label, "", 0, 0.0, 0.0, "", "", "", VariancePolicyStatus.OPEN);
    }
}
