package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public final class JournalMilestoneRules {
    private JournalMilestoneRules() {}

    public static JournalMilestoneValidator defaultJournalMilestoneValidator() {
        return new JournalMilestoneValidator(
                new ArrayList<>(List.of(
                        new JournalMilestoneCodePrefixRule("REF"),
                        new JournalMilestoneAmountRangeRule(3.0, 4852.4),
                        new JournalMilestoneDescriptionLengthRule(1000),
                        new JournalMilestoneRequiredCodeRule("journal milestone needs this field"),
                        new JournalMilestoneRequiredDescriptionRule("journal milestone needs a value"),
                        new JournalMilestoneApprovalLimitRangeRule(6.9, 2902.7))));
    }
}
