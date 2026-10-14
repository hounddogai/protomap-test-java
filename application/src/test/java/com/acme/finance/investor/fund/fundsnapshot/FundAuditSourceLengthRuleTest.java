package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAuditSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        FundAuditSourceLengthRule rule = new FundAuditSourceLengthRule(120);
        FundAudit item = FundAudits.newFundAudit("x", "y");
        item.setSource("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
