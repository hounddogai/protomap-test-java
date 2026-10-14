package com.acme.finance.closeops.elimination.policy;

public final class EliminationPolicies {
    private EliminationPolicies() {}

    /** Starts a elimination policy in status planned. */
    public static EliminationPolicy newEliminationPolicy(String code, String name) {
        return new EliminationPolicy(code, name, 0, 0, 0, EliminationPolicyStatus.PLANNED);
    }
}
