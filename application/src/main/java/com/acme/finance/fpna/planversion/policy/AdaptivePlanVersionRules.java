package com.acme.finance.fpna.planversion.policy;

public final class AdaptivePlanVersionRules {
    private AdaptivePlanVersionRules() {}

    /** Starts a adaptive plan version rule in status open. */
    public static AdaptivePlanVersionRule newAdaptivePlanVersionRule(String code, String name) {
        return new AdaptivePlanVersionRule(code, name, 0.0, "", "", AdaptivePlanVersionRuleStatus.OPEN);
    }
}
