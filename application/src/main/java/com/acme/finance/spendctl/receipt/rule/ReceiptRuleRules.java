package com.acme.finance.spendctl.receipt.rule;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptRuleRules {
    private ReceiptRuleRules() {}

    public static ReceiptRuleValidator defaultReceiptRuleValidator() {
        return new ReceiptRuleValidator(
                new ArrayList<>(List.of(
                        new ReceiptRuleRequiredCodeRule("receipt rule needs this field"),
                        new ReceiptRuleCodePrefixRule("OPS"),
                        new ReceiptRuleAllowedUnitRule(new ArrayList<>(List.of("rolling", "seasonal"))),
                        new ReceiptRuleArchivedGuardRule(0.2),
                        new ReceiptRuleRequiredTitleRule("receipt rule needs an entry"),
                        new ReceiptRuleCodeLengthRule(255))));
    }
}
