package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public final class JournalSummaryRules {
    private JournalSummaryRules() {}

    public static JournalSummaryValidator defaultJournalSummaryValidator() {
        return new JournalSummaryValidator(
                new ArrayList<>(List.of(
                        new JournalSummaryRequiredPhoneRule("journal summary needs this field"),
                        new JournalSummaryAllowedCodeRule(new ArrayList<>(List.of("strict"))),
                        new JournalSummaryBookingDateRangeRule(255, 3600),
                        new JournalSummaryPhoneLengthRule(3600),
                        new JournalSummaryFxRateRangeRule(5.8, 3989.4),
                        new JournalSummaryRequiredCodeRule("journal summary needs this field"))));
    }
}
