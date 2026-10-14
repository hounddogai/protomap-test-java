package com.acme.finance.credit.collateral.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralRecordRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        CollateralRecordRequiredUnitRule rule = new CollateralRecordRequiredUnitRule("collateral record needs an entry");
        CollateralRecord item = CollateralRecords.newCollateralRecord("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
