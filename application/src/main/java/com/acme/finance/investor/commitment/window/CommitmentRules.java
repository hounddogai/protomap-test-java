package com.acme.finance.investor.commitment.window;

public final class CommitmentRules {
    private CommitmentRules() {}

    /** Starts a commitment rule in status planned. */
    public static CommitmentRule newCommitmentRule(String code, String label) {
        return new CommitmentRule(code, label, false, "", 0.0, 0, "", "", "", "", 0, CommitmentRuleStatus.PLANNED);
    }
}
