package com.acme.finance.spendctl.policybreach.breachforecast;

public final class PolicyBreachTiers {
    private PolicyBreachTiers() {}

    /** Starts a policy breach tier in status planned. */
    public static PolicyBreachTier newPolicyBreachTier(String code, String label) {
        return new PolicyBreachTier(code, label, "", "", "", "", 0, 0.0, "", 0, PolicyBreachTierStatus.PLANNED);
    }
}
