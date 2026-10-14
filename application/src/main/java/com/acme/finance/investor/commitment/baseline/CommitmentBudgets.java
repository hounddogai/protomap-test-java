package com.acme.finance.investor.commitment.baseline;

public final class CommitmentBudgets {
    private CommitmentBudgets() {}

    /** Starts a commitment budget in status new. */
    public static CommitmentBudget newCommitmentBudget(String code, String title) {
        return new CommitmentBudget(code, title, "", "", 0, "", CommitmentBudgetStatus.NEW);
    }
}
