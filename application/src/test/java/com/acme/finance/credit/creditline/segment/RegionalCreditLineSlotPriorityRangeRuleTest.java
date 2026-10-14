package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCreditLineSlotPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        RegionalCreditLineSlotPriorityRangeRule rule = new RegionalCreditLineSlotPriorityRangeRule(80, 255);
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("x", "y");
        item.setPriority(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
