package com.acme.finance.spendctl.receipt.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptPlanRules {
    private ReceiptPlanRules() {}

    public static ReceiptPlanValidator defaultReceiptPlanValidator() {
        return new ReceiptPlanValidator(
                new ArrayList<>(List.of(
                        new ReceiptPlanNameLengthRule(86400),
                        new ReceiptPlanCodePrefixRule("ACM"),
                        new ReceiptPlanVisibleGuardRule(80),
                        new ReceiptPlanAllowedCodeRule(new ArrayList<>(List.of("regional", "default"))),
                        new ReceiptPlanFxRateRangeRule(1.7, 4079.5),
                        new ReceiptPlanBudgetRangeRule(2.0, 4494.1))));
    }
}
