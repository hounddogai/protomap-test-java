package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardExceptionMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PurchaseCardExceptionMinimumRangeRule rule = new PurchaseCardExceptionMinimumRangeRule(5.7, 4408.5);
        PurchaseCardException item = PurchaseCardExceptions.newPurchaseCardException("x", "y");
        item.setMinimum(4410.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
