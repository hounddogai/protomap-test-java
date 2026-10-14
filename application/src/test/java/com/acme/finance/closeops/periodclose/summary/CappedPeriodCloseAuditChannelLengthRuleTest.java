package com.acme.finance.closeops.periodclose.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPeriodCloseAuditChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        CappedPeriodCloseAuditChannelLengthRule rule = new CappedPeriodCloseAuditChannelLengthRule(120);
        CappedPeriodCloseAudit item = CappedPeriodCloseAudits.newCappedPeriodCloseAudit("x", "y");
        item.setChannel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
