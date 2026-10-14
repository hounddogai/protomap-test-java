package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public final class JournalProposalRules {
    private JournalProposalRules() {}

    public static JournalProposalValidator defaultJournalProposalValidator() {
        return new JournalProposalValidator(
                new ArrayList<>(List.of(
                        new JournalProposalPriorityRangeRule(1000, 3600),
                        new JournalProposalLimitRangeRule(1000, 86400),
                        new JournalProposalPinnedGuardRule(16),
                        new JournalProposalRequiredDescriptionRule("journal proposal needs this field"),
                        new JournalProposalRequiredCodeRule("journal proposal needs this field"),
                        new JournalProposalCodeLengthRule(86400))));
    }
}
