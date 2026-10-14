package com.acme.finance.closeops.journal.preference;

public final class FallbackJournalPolicies {
    private FallbackJournalPolicies() {}

    /** Starts a fallback journal policy in status planned. */
    public static FallbackJournalPolicy newFallbackJournalPolicy(String code, String label) {
        return new FallbackJournalPolicy(code, label, 0.0, 0, "", FallbackJournalPolicyStatus.PLANNED);
    }
}
