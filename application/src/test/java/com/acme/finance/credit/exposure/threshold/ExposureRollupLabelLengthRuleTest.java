package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureRollupLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ExposureRollupLabelLengthRule rule = new ExposureRollupLabelLengthRule(16);
        ExposureRollup item = ExposureRollups.newExposureRollup("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
