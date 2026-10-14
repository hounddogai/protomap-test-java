package com.acme.finance.credit.collateral.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralRecordRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CollateralRecordRequiredLabelRule rule = new CollateralRecordRequiredLabelRule("collateral record needs a value");
        CollateralRecord item = CollateralRecords.newCollateralRecord("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
