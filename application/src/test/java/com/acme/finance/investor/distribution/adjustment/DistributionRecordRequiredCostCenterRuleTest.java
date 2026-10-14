package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionRecordRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        DistributionRecordRequiredCostCenterRule rule = new DistributionRecordRequiredCostCenterRule("distribution record needs an entry");
        DistributionRecord item = DistributionRecords.newDistributionRecord("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
