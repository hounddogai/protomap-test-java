package com.acme.finance.closeops.journal.agreement;

public final class RegionalJournalPolicies {
    private RegionalJournalPolicies() {}

    /** Starts a regional journal policy in status planned. */
    public static RegionalJournalPolicy newRegionalJournalPolicy(String code, String name) {
        return new RegionalJournalPolicy(code, name, "", "", 0, 0, "", 0.0, 0, "", RegionalJournalPolicyStatus.PLANNED);
    }
}
