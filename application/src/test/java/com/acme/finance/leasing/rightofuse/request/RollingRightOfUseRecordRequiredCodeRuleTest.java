package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRightOfUseRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingRightOfUseRecordRequiredCodeRule rule = new RollingRightOfUseRecordRequiredCodeRule("rolling right of use record needs this field");
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
