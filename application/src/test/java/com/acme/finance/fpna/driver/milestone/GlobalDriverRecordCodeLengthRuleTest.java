package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalDriverRecordCodeLengthRule rule = new GlobalDriverRecordCodeLengthRule(86400);
        GlobalDriverRecord item = GlobalDriverRecords.newGlobalDriverRecord("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
