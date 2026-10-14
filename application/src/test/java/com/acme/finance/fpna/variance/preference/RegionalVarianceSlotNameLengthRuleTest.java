package com.acme.finance.fpna.variance.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalVarianceSlotNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalVarianceSlotNameLengthRule rule = new RegionalVarianceSlotNameLengthRule(32);
        RegionalVarianceSlot item = RegionalVarianceSlots.newRegionalVarianceSlot("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
