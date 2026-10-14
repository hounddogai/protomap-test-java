package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryAllocationSlotRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PrimaryAllocationSlotRequiredEntityCodeRule rule = new PrimaryAllocationSlotRequiredEntityCodeRule("primary allocation slot needs this field");
        PrimaryAllocationSlot item = PrimaryAllocationSlots.newPrimaryAllocationSlot("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
