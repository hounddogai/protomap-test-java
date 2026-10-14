package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDistributionProfileLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalDistributionProfileLabelLengthRule rule = new GlobalDistributionProfileLabelLengthRule(3600);
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
