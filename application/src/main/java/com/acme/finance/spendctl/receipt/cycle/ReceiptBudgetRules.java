package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptBudgetRules {
    private ReceiptBudgetRules() {}

    public static ReceiptBudgetValidator defaultReceiptBudgetValidator() {
        return new ReceiptBudgetValidator(
                new ArrayList<>(List.of(
                        new ReceiptBudgetPinnedGuardRule(255),
                        new ReceiptBudgetCodePrefixRule("OPS"),
                        new ReceiptBudgetExposureRangeRule(4.3, 1641.5),
                        new ReceiptBudgetRequiredPhoneRule("receipt budget needs this field"),
                        new ReceiptBudgetUnitLengthRule(86400),
                        new ReceiptBudgetLabelLengthRule(32))));
    }
}
