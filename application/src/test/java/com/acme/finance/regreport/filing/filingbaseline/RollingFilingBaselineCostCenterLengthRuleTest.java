package com.acme.finance.regreport.filing.filingbaseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingFilingBaselineCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        RollingFilingBaselineCostCenterLengthRule rule = new RollingFilingBaselineCostCenterLengthRule(80);
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("x", "y");
        item.setCostCenter("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
