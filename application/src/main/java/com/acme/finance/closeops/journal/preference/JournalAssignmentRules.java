package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public final class JournalAssignmentRules {
    private JournalAssignmentRules() {}

    public static JournalAssignmentValidator defaultJournalAssignmentValidator() {
        return new JournalAssignmentValidator(
                new ArrayList<>(List.of(
                        new JournalAssignmentDiscountRangeRule(2.5, 241.3),
                        new JournalAssignmentBudgetRangeRule(6.4, 1022.8),
                        new JournalAssignmentNameLengthRule(255),
                        new JournalAssignmentFxRateRangeRule(4.9, 1814.5),
                        new JournalAssignmentCodeLengthRule(120),
                        new JournalAssignmentTitleLengthRule(80))));
    }
}
