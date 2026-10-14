package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduleLedgerRequiredCodeRule rule = new ScheduleLedgerRequiredCodeRule("schedule ledger needs an entry");
        ScheduleLedger item = ScheduleLedgers.newScheduleLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
