package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRightOfUseRecordRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingRightOfUseRecordRequiredTitleRule rule = new RollingRightOfUseRecordRequiredTitleRule("rolling right of use record needs this field");
        RollingRightOfUseRecord item = RollingRightOfUseRecords.newRollingRightOfUseRecord("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
