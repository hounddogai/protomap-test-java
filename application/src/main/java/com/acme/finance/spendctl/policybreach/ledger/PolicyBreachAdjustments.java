package com.acme.finance.spendctl.policybreach.ledger;

public final class PolicyBreachAdjustments {
    private PolicyBreachAdjustments() {}

    /** Starts a policy breach adjustment in status planned. */
    public static PolicyBreachAdjustment newPolicyBreachAdjustment(String code, String name) {
        return new PolicyBreachAdjustment(code, name, 0, 0.0, 0, 0, PolicyBreachAdjustmentStatus.PLANNED);
    }
}
