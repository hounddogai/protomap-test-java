package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionSummaryRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ProvisionSummaryRequiredCostCenterRule rule = new ProvisionSummaryRequiredCostCenterRule("provision summary needs an entry");
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
