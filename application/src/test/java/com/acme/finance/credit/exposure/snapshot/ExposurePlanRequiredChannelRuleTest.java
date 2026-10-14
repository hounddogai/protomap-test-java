package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposurePlanRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        ExposurePlanRequiredChannelRule rule = new ExposurePlanRequiredChannelRule("exposure plan needs an entry");
        ExposurePlan item = ExposurePlans.newExposurePlan("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
