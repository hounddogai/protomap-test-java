package com.acme.finance.investor.distribution.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionThresholdRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        DistributionThresholdRequiredCurrencyRule rule = new DistributionThresholdRequiredCurrencyRule("distribution threshold needs an entry");
        DistributionThreshold item = DistributionThresholds.newDistributionThreshold("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
