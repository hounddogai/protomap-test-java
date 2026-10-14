package com.acme.finance.investor.commitment.forecast;

public final class CommitmentSummaries {
    private CommitmentSummaries() {}

    /** Starts a commitment summary in status created. */
    public static CommitmentSummary newCommitmentSummary(String code, String title) {
        return new CommitmentSummary(code, title, 0.0, 0.0, "", 0.0, "", CommitmentSummaryStatus.CREATED);
    }
}
