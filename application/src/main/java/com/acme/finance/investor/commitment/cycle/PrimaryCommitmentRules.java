package com.acme.finance.investor.commitment.cycle;

public final class PrimaryCommitmentRules {
    private PrimaryCommitmentRules() {}

    /** Starts a primary commitment rule in status idle. */
    public static PrimaryCommitmentRule newPrimaryCommitmentRule(String code, String title) {
        return new PrimaryCommitmentRule(
                code,
                title,
                false,
                false,
                "",
                "",
                0,
                0,
                "",
                0,
                "",
                PrimaryCommitmentRuleStatus.IDLE);
    }
}
