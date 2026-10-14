package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StatutoryReturnRecordCodeLengthRule rule = new StatutoryReturnRecordCodeLengthRule(120);
        StatutoryReturnRecord item = StatutoryReturnRecords.newStatutoryReturnRecord("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
