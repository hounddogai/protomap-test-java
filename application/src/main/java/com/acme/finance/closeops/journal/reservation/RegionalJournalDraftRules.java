package com.acme.finance.closeops.journal.reservation;

import java.util.ArrayList;
import java.util.List;

public final class RegionalJournalDraftRules {
    private RegionalJournalDraftRules() {}

    public static RegionalJournalDraftValidator defaultRegionalJournalDraftValidator() {
        return new RegionalJournalDraftValidator(
                new ArrayList<>(List.of(
                        new RegionalJournalDraftRequiredTitleRule("regional journal draft needs an entry"),
                        new RegionalJournalDraftChannelLengthRule(86400),
                        new RegionalJournalDraftCodePrefixRule("REF"),
                        new RegionalJournalDraftRequiredChannelRule("regional journal draft needs this field"))));
    }
}
