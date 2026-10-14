package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DistributionWindowRequiredCodeRule rule = new DistributionWindowRequiredCodeRule("distribution window needs this field");
        DistributionWindow item = DistributionWindows.newDistributionWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
