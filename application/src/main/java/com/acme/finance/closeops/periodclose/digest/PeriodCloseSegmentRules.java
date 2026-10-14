package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseSegmentRules {
    private PeriodCloseSegmentRules() {}

    public static PeriodCloseSegmentValidator defaultPeriodCloseSegmentValidator() {
        return new PeriodCloseSegmentValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseSegmentRequiredCodeRule("period close segment needs a value"),
                        new PeriodCloseSegmentCurrencyLengthRule(3600),
                        new PeriodCloseSegmentChannelLengthRule(16),
                        new PeriodCloseSegmentCodeLengthRule(1000),
                        new PeriodCloseSegmentAllowedTitleRule(new ArrayList<>(List.of("global", "rolling"))),
                        new PeriodCloseSegmentQuantityRangeRule(255, 1000))));
    }
}
