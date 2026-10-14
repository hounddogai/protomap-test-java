package com.acme.finance.closeops.journal.journalpolicy;

public final class WeightedJournalPolicies {
    private WeightedJournalPolicies() {}

    /** Starts a weighted journal policy in status idle. */
    public static WeightedJournalPolicy newWeightedJournalPolicy(String code, String title) {
        return new WeightedJournalPolicy(code, title, 0.0, "", 0, WeightedJournalPolicyStatus.IDLE);
    }
}
