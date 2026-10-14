package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public final class RegionalReceiptRuleRules {
    private RegionalReceiptRuleRules() {}

    public static RegionalReceiptRuleValidator defaultRegionalReceiptRuleValidator() {
        return new RegionalReceiptRuleValidator(
                new ArrayList<>(List.of(
                        new RegionalReceiptRuleAttemptsRangeRule(64, 255),
                        new RegionalReceiptRuleTitleLengthRule(120),
                        new RegionalReceiptRuleRequiredTitleRule("regional receipt rule needs this field"),
                        new RegionalReceiptRuleCostRangeRule(0.9, 2953.0),
                        new RegionalReceiptRuleCodeLengthRule(255),
                        new RegionalReceiptRuleUpdatedAtRangeRule(64, 1000))));
    }
}
