package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionRecordCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CashPositionRecordCeilingRangeRule rule = new CashPositionRecordCeilingRangeRule(6.4, 3422.1);
        CashPositionRecord item = CashPositionRecords.newCashPositionRecord("x", "y");
        item.setCeiling(3423.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
