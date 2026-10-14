package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public final class FallbackFilingScheduleRules {
    private FallbackFilingScheduleRules() {}

    public static FallbackFilingScheduleValidator defaultFallbackFilingScheduleValidator() {
        return new FallbackFilingScheduleValidator(
                new ArrayList<>(List.of(
                        new FallbackFilingScheduleCreatedAtRangeRule(32, 80),
                        new FallbackFilingScheduleSummaryLengthRule(120),
                        new FallbackFilingScheduleAllowedNameRule(new ArrayList<>(List.of("capped"))),
                        new FallbackFilingScheduleApprovedGuardRule(86400),
                        new FallbackFilingScheduleCodePrefixRule("ACM"))));
    }
}
