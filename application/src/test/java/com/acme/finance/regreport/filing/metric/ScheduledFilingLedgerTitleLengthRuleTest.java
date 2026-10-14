package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledFilingLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScheduledFilingLedgerTitleLengthRule rule = new ScheduledFilingLedgerTitleLengthRule(120);
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
