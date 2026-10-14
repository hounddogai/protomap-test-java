package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingAdjustmentRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        WithholdingAdjustmentRequiredCostCenterRule rule = new WithholdingAdjustmentRequiredCostCenterRule("withholding adjustment needs a value");
        WithholdingAdjustment item = WithholdingAdjustments.newWithholdingAdjustment("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
