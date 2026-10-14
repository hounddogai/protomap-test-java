package com.acme.finance.closeops.journal.threshold;

import java.util.ArrayList;
import java.util.List;

public final class JournalNoticeRules {
    private JournalNoticeRules() {}

    public static JournalNoticeValidator defaultJournalNoticeValidator() {
        return new JournalNoticeValidator(
                new ArrayList<>(List.of(
                        new JournalNoticeTitleLengthRule(64),
                        new JournalNoticeRequiredTitleRule("journal notice needs a value"),
                        new JournalNoticeTenorDaysRangeRule(16, 3600))));
    }
}
