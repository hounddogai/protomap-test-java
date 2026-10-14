package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverRecordRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalDriverRecordRequiredCodeRule rule = new GlobalDriverRecordRequiredCodeRule("global driver record needs this field");
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
