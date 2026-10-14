package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPurchaseCardAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedPurchaseCardAllocationRequiredCodeRule rule = new WeightedPurchaseCardAllocationRequiredCodeRule("weighted purchase card allocation needs this field");
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
