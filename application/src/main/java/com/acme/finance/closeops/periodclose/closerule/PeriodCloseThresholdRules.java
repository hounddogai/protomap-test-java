package com.acme.finance.closeops.periodclose.closerule;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseThresholdRules {
    private PeriodCloseThresholdRules() {}

    public static PeriodCloseThresholdValidator defaultPeriodCloseThresholdValidator() {
        return new PeriodCloseThresholdValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseThresholdEntityCodeLengthRule(80),
                        new PeriodCloseThresholdCurrencyLengthRule(16),
                        new PeriodCloseThresholdRequiredCurrencyRule("period close threshold needs this field"),
                        new PeriodCloseThresholdRequiredCodeRule("period close threshold needs a value"),
                        new PeriodCloseThresholdRequiredTitleRule("period close threshold needs this field"))));
    }
}
