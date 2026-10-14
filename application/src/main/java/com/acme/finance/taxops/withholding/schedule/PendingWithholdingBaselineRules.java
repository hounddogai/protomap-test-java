package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public final class PendingWithholdingBaselineRules {
    private PendingWithholdingBaselineRules() {}

    public static PendingWithholdingBaselineValidator defaultPendingWithholdingBaselineValidator() {
        return new PendingWithholdingBaselineValidator(
                new ArrayList<>(List.of(
                        new PendingWithholdingBaselineCodeLengthRule(64),
                        new PendingWithholdingBaselineAllowedFiscalPeriodRule(new ArrayList<>()),
                        new PendingWithholdingBaselineThresholdRangeRule(2.4, 4157.6))));
    }
}
