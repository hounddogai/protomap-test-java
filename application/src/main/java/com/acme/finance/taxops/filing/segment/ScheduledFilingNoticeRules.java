package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledFilingNoticeRules {
    private ScheduledFilingNoticeRules() {}

    public static ScheduledFilingNoticeValidator defaultScheduledFilingNoticeValidator() {
        return new ScheduledFilingNoticeValidator(
                new ArrayList<>(List.of(
                        new ScheduledFilingNoticeCodePrefixRule("X"),
                        new ScheduledFilingNoticeRequiredCodeRule("scheduled filing notice needs an entry"),
                        new ScheduledFilingNoticeTenorDaysRangeRule(64, 80),
                        new ScheduledFilingNoticeAllowedCodeRule(new ArrayList<>(List.of("scheduled", "legacy", "default"))))));
    }
}
