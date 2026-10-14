package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveFundAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveFundAuditCodeLengthRule rule = new AdaptiveFundAuditCodeLengthRule(1000);
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
