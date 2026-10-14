package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPurchaseCardAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedPurchaseCardAllocationCodeLengthRule rule = new WeightedPurchaseCardAllocationCodeLengthRule(1000);
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
