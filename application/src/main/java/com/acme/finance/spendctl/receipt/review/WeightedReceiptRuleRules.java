package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.List;

public final class WeightedReceiptRuleRules {
    private WeightedReceiptRuleRules() {}

    public static WeightedReceiptRuleValidator defaultWeightedReceiptRuleValidator() {
        return new WeightedReceiptRuleValidator(
                new ArrayList<>(List.of(
                        new WeightedReceiptRuleAllowedUnitRule(new ArrayList<>(List.of("weighted", "primary"))),
                        new WeightedReceiptRuleVersionRangeRule(1000, 3600),
                        new WeightedReceiptRuleGraceDaysRangeRule(255, 3600),
                        new WeightedReceiptRuleNameLengthRule(64))));
    }
}
