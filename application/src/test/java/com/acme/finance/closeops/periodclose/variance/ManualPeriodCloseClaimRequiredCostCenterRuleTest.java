package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualPeriodCloseClaimRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ManualPeriodCloseClaimRequiredCostCenterRule rule = new ManualPeriodCloseClaimRequiredCostCenterRule("manual period close claim needs this field");
        ManualPeriodCloseClaim item = ManualPeriodCloseClaims.newManualPeriodCloseClaim("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
