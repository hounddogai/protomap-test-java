package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleLedgerEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        ScheduleLedgerEntityCodeLengthRule rule = new ScheduleLedgerEntityCodeLengthRule(255);
        ScheduleLedger item = ScheduleLedgers.newScheduleLedger("x", "y");
        item.setEntityCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
