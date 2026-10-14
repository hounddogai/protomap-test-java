package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureSlotUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        ExposureSlotUnitLengthRule rule = new ExposureSlotUnitLengthRule(80);
        ExposureSlot item = ExposureSlots.newExposureSlot("x", "y");
        item.setUnit("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
