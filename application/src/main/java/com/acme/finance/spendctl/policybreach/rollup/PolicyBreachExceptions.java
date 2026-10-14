package com.acme.finance.spendctl.policybreach.rollup;

public final class PolicyBreachExceptions {
    private PolicyBreachExceptions() {}

    /** Starts a policy breach exception in status planned. */
    public static PolicyBreachException newPolicyBreachException(String code, String label) {
        return new PolicyBreachException(code, label, 0, 0, 0, PolicyBreachExceptionStatus.PLANNED);
    }
}
