package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalReceiptRuleCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        RegionalReceiptRuleCostRangeRule rule = new RegionalReceiptRuleCostRangeRule(4.1, 704.4);
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("x", "y");
        item.setCost(705.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
