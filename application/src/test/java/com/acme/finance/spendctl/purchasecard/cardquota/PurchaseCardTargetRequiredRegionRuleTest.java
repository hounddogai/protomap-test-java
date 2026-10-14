package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardTargetRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PurchaseCardTargetRequiredRegionRule rule = new PurchaseCardTargetRequiredRegionRule("purchase card target needs a value");
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
