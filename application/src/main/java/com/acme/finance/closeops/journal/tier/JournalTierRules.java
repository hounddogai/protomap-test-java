package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public final class JournalTierRules {
    private JournalTierRules() {}

    public static JournalTierValidator defaultJournalTierValidator() {
        return new JournalTierValidator(
                new ArrayList<>(List.of(
                        new JournalTierCodeLengthRule(80),
                        new JournalTierRequiredChannelRule("journal tier needs a value"),
                        new JournalTierCodePrefixRule("X"),
                        new JournalTierPinnedGuardRule(16),
                        new JournalTierRetriesRangeRule(32, 120),
                        new JournalTierChannelLengthRule(120))));
    }
}
