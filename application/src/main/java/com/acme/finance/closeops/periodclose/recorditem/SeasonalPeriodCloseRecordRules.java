package com.acme.finance.closeops.periodclose.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalPeriodCloseRecordRules {
    private SeasonalPeriodCloseRecordRules() {}

    public static SeasonalPeriodCloseRecordValidator defaultSeasonalPeriodCloseRecordValidator() {
        return new SeasonalPeriodCloseRecordValidator(
                new ArrayList<>(List.of(
                        new SeasonalPeriodCloseRecordCodePrefixRule("ACM"),
                        new SeasonalPeriodCloseRecordChecksumLengthRule(120),
                        new SeasonalPeriodCloseRecordReviewerLengthRule(120),
                        new SeasonalPeriodCloseRecordCodeLengthRule(16),
                        new SeasonalPeriodCloseRecordExposureRangeRule(5.7, 4509.8))));
    }
}
