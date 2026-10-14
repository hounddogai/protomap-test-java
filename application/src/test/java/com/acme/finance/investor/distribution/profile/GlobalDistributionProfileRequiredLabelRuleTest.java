package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDistributionProfileRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalDistributionProfileRequiredLabelRule rule = new GlobalDistributionProfileRequiredLabelRule("global distribution profile needs a value");
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
