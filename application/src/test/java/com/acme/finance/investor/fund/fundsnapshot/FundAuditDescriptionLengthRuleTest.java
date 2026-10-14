package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FundAuditDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        FundAuditDescriptionLengthRule rule = new FundAuditDescriptionLengthRule(86400);
        FundAudit item = FundAudits.newFundAudit("x", "y");
        item.setDescription("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
