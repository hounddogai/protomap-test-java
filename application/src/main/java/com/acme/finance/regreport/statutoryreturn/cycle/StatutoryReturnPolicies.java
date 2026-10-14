package com.acme.finance.regreport.statutoryreturn.cycle;

public final class StatutoryReturnPolicies {
    private StatutoryReturnPolicies() {}

    /** Starts a statutory return policy in status created. */
    public static StatutoryReturnPolicy newStatutoryReturnPolicy(String code, String title) {
        return new StatutoryReturnPolicy(code, title, 0, 0.0, 0.0, 0, 0, 0, "", StatutoryReturnPolicyStatus.CREATED);
    }
}
