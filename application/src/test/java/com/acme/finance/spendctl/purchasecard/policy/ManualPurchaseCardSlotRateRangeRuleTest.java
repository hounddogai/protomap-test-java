package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualPurchaseCardSlotRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        ManualPurchaseCardSlotRateRangeRule rule = new ManualPurchaseCardSlotRateRangeRule(0.0, 1037.6);
        ManualPurchaseCardSlot item = ManualPurchaseCardSlots.newManualPurchaseCardSlot("x", "y");
        item.setRate(1039.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
