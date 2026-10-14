package com.acme.finance.closeops.journal.journalmapping;

public final class AdaptiveJournalMappings {
    private AdaptiveJournalMappings() {}

    /** Starts a adaptive journal mapping in status new. */
    public static AdaptiveJournalMapping newAdaptiveJournalMapping(String code, String title) {
        return new AdaptiveJournalMapping(
                code,
                title,
                0,
                0.0,
                0.0,
                0.0,
                false,
                "",
                0.0,
                0,
                false,
                AdaptiveJournalMappingStatus.NEW);
    }
}
