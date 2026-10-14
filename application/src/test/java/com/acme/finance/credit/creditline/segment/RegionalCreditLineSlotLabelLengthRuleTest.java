package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCreditLineSlotLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        RegionalCreditLineSlotLabelLengthRule rule = new RegionalCreditLineSlotLabelLengthRule(86400);
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
