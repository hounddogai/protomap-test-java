package com.acme.finance.closeops.journal.policy;

public final class JournalPolicies {
    private JournalPolicies() {}

    /** Starts a journal policy in status created. */
    public static JournalPolicy newJournalPolicy(String code, String title) {
        return new JournalPolicy(code, title, "", 0, "", 0, 0.0, 0, 0, "", JournalPolicyStatus.CREATED);
    }
}
