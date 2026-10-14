package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PolicyBreachDraftCodeLengthRule rule = new PolicyBreachDraftCodeLengthRule(64);
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
