package com.acme.finance.investor.distribution.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionWindowRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        DistributionWindowRequiredCostCenterRule rule = new DistributionWindowRequiredCostCenterRule("distribution window needs a value");
        DistributionWindow item = DistributionWindows.newDistributionWindow("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
