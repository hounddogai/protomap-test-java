package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDistributionProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalDistributionProfileRequiredCodeRule rule = new GlobalDistributionProfileRequiredCodeRule("global distribution profile needs an entry");
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
