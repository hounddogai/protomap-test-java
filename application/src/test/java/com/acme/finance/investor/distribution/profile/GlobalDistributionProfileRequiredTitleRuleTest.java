package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDistributionProfileRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        GlobalDistributionProfileRequiredTitleRule rule = new GlobalDistributionProfileRequiredTitleRule("global distribution profile needs this field");
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
