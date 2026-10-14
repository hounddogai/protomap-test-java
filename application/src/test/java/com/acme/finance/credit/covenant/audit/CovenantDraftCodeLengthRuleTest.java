package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantDraftCodeLengthRule rule = new CovenantDraftCodeLengthRule(86400);
        CovenantDraft item = CovenantDrafts.newCovenantDraft("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
