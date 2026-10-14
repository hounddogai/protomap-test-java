package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public final class JournalPolicyRules {
    private JournalPolicyRules() {}

    public static JournalPolicyValidator defaultJournalPolicyValidator() {
        return new JournalPolicyValidator(
                new ArrayList<>(List.of(
                        new JournalPolicyTitleLengthRule(64),
                        new JournalPolicyAllowedTitleRule(new ArrayList<>(List.of("default"))),
                        new JournalPolicyBookingDateRangeRule(16, 120),
                        new JournalPolicyRequiredNotesRule("journal policy needs a value"))));
    }
}
