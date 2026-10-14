package com.acme.finance.credit.collateral.policy;

public final class CollateralPolicies {
    private CollateralPolicies() {}

    /** Starts a collateral policy in status new. */
    public static CollateralPolicy newCollateralPolicy(String code, String label) {
        return new CollateralPolicy(code, label, 0, "", 0, CollateralPolicyStatus.NEW);
    }
}
