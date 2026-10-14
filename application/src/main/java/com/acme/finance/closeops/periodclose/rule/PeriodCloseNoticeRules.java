package com.acme.finance.closeops.periodclose.rule;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseNoticeRules {
    private PeriodCloseNoticeRules() {}

    public static PeriodCloseNoticeValidator defaultPeriodCloseNoticeValidator() {
        return new PeriodCloseNoticeValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseNoticeRequiredNameRule("period close notice needs this field"),
                        new PeriodCloseNoticeDurationMinutesRangeRule(32, 255),
                        new PeriodCloseNoticeCodePrefixRule("OPS"),
                        new PeriodCloseNoticeRequiredLabelRule("period close notice needs a value"),
                        new PeriodCloseNoticeNameLengthRule(32),
                        new PeriodCloseNoticeLabelLengthRule(64))));
    }
}
