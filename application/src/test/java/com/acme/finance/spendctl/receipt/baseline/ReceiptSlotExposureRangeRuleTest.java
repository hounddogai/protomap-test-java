package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptSlotExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        ReceiptSlotExposureRangeRule rule = new ReceiptSlotExposureRangeRule(6.1, 381.4);
        ReceiptSlot item = ReceiptSlots.newReceiptSlot("x", "y");
        item.setExposure(382.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
