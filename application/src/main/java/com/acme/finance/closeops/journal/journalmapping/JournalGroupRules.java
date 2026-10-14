package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public final class JournalGroupRules {
    private JournalGroupRules() {}

    public static JournalGroupValidator defaultJournalGroupValidator() {
        return new JournalGroupValidator(
                new ArrayList<>(List.of(
                        new JournalGroupCodeLengthRule(16),
                        new JournalGroupBudgetRangeRule(8.5, 1395.1),
                        new JournalGroupRequiredTitleRule("journal group needs a value"),
                        new JournalGroupRequiredChannelRule("journal group needs an entry"),
                        new JournalGroupCeilingRangeRule(8.4, 4146.6))));
    }
}
