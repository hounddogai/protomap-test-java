package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineMetricRules {
    private CreditLineMetricRules() {}

    public static CreditLineMetricValidator defaultCreditLineMetricValidator() {
        return new CreditLineMetricValidator(
                new ArrayList<>(List.of(
                        new CreditLineMetricRequiredCodeRule("credit line metric needs this field"),
                        new CreditLineMetricAllowedLedgerCodeRule(new ArrayList<>(List.of("default", "weighted"))),
                        new CreditLineMetricBudgetRangeRule(2.8, 1172.4),
                        new CreditLineMetricLedgerCodeLengthRule(120),
                        new CreditLineMetricCodeLengthRule(32))));
    }
}
