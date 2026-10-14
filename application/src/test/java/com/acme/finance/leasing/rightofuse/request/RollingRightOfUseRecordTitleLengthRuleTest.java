package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRightOfUseRecordTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingRightOfUseRecordTitleLengthRule rule = new RollingRightOfUseRecordTitleLengthRule(1000);
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
