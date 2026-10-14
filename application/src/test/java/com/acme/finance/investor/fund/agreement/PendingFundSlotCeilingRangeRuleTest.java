package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingFundSlotCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        PendingFundSlotCeilingRangeRule rule = new PendingFundSlotCeilingRangeRule(2.3, 1623.8);
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("x", "y");
        item.setCeiling(1625.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
