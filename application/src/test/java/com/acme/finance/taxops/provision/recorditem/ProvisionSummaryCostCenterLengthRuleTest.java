package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionSummaryCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ProvisionSummaryCostCenterLengthRule rule = new ProvisionSummaryCostCenterLengthRule(16);
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("x", "y");
        item.setCostCenter("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
