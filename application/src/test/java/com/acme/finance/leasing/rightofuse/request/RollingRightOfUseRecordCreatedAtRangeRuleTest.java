package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRightOfUseRecordCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        RollingRightOfUseRecordCreatedAtRangeRule rule = new RollingRightOfUseRecordCreatedAtRangeRule(64, 86400);
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("x", "y");
        item.setCreatedAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
