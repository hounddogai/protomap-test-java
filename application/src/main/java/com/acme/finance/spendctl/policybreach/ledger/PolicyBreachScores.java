package com.acme.finance.spendctl.policybreach.ledger;

public final class PolicyBreachScores {
    private PolicyBreachScores() {}

    /** Starts a policy breach score in status open. */
    public static PolicyBreachScore newPolicyBreachScore(String code, String name) {
        return new PolicyBreachScore(code, name, 0, 0.0, 0, "", 0.0, "", "", "", PolicyBreachScoreStatus.OPEN);
    }
}
