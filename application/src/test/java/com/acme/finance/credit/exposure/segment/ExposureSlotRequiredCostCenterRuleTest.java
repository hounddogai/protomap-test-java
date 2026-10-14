package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureSlotRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ExposureSlotRequiredCostCenterRule rule = new ExposureSlotRequiredCostCenterRule("exposure slot needs a value");
        ExposureSlot item = ExposureSlots.newExposureSlot("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
