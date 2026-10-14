package com.acme.finance.credit.exposure.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedExposureTemplateRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        WeightedExposureTemplateRequiredChannelRule rule = new WeightedExposureTemplateRequiredChannelRule("weighted exposure template needs a value");
        WeightedExposureTemplate item = WeightedExposureTemplates.newWeightedExposureTemplate("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
