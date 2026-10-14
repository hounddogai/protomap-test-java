package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public final class JournalScheduleRules {
    private JournalScheduleRules() {}

    public static JournalScheduleValidator defaultJournalScheduleValidator() {
        return new JournalScheduleValidator(
                new ArrayList<>(List.of(
                        new JournalScheduleGlAccountLengthRule(1000),
                        new JournalScheduleRequiredGlAccountRule("journal schedule needs an entry"),
                        new JournalScheduleRequiredCodeRule("journal schedule needs an entry"),
                        new JournalScheduleCodeLengthRule(64),
                        new JournalScheduleCodePrefixRule("ACM"))));
    }
}
