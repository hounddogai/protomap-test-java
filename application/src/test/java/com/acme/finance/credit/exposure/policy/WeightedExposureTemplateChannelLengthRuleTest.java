package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedExposureTemplateChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        WeightedExposureTemplateChannelLengthRule rule = new WeightedExposureTemplateChannelLengthRule(120);
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("x", "y");
        item.setChannel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
