package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRightOfUseRecordCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        RollingRightOfUseRecordCeilingRangeRule rule = new RollingRightOfUseRecordCeilingRangeRule(9.2, 228.1);
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("x", "y");
        item.setCeiling(229.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
