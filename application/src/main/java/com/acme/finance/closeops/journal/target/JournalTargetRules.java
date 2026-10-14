package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public final class JournalTargetRules {
    private JournalTargetRules() {}

    public static JournalTargetValidator defaultJournalTargetValidator() {
        return new JournalTargetValidator(
                new ArrayList<>(List.of(
                        new JournalTargetSourceLengthRule(255),
                        new JournalTargetCodeLengthRule(86400),
                        new JournalTargetContactEmailLengthRule(16),
                        new JournalTargetBatchSizeRangeRule(16, 80),
                        new JournalTargetRequiredNameRule("journal target needs a value"))));
    }
}
