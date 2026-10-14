package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryReceiptRuleRules {
    private PrimaryReceiptRuleRules() {}

    public static PrimaryReceiptRuleValidator defaultPrimaryReceiptRuleValidator() {
        return new PrimaryReceiptRuleValidator(
                new ArrayList<>(List.of(
                        new PrimaryReceiptRuleCodePrefixRule("ACM"),
                        new PrimaryReceiptRuleAllowedCodeRule(new ArrayList<>(List.of("lenient", "tiered", "adaptive"))),
                        new PrimaryReceiptRuleTenorDaysRangeRule(16, 120),
                        new PrimaryReceiptRuleRequiredNameRule("primary receipt rule needs a value"),
                        new PrimaryReceiptRuleCodeLengthRule(80),
                        new PrimaryReceiptRuleNameLengthRule(16))));
    }
}
