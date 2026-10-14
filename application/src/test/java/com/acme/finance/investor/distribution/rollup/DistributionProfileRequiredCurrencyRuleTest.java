package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionProfileRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        DistributionProfileRequiredCurrencyRule rule = new DistributionProfileRequiredCurrencyRule("distribution profile needs this field");
        DistributionProfile item = DistributionProfiles.newDistributionProfile("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
