package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDistributionProfileCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalDistributionProfileCodeLengthRule rule = new GlobalDistributionProfileCodeLengthRule(1000);
        GlobalDistributionProfile item = GlobalDistributionProfiles.newGlobalDistributionProfile("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
