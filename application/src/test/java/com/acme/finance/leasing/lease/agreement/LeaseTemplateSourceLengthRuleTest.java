package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseTemplateSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        LeaseTemplateSourceLengthRule rule = new LeaseTemplateSourceLengthRule(86400);
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("x", "y");
        item.setSource("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
