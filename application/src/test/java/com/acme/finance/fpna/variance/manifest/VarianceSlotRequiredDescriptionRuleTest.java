package com.acme.finance.fpna.variance.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceSlotRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        VarianceSlotRequiredDescriptionRule rule = new VarianceSlotRequiredDescriptionRule("variance slot needs this field");
        VarianceSlot item = VarianceSlots.newVarianceSlot("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
