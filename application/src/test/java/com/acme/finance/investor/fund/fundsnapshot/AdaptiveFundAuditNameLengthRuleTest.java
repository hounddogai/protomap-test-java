package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveFundAuditNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AdaptiveFundAuditNameLengthRule rule = new AdaptiveFundAuditNameLengthRule(3600);
        AdaptiveFundAudit item = AdaptiveFundAudits.newAdaptiveFundAudit("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
