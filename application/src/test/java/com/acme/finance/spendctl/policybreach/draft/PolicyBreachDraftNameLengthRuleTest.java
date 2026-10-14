package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachDraftNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PolicyBreachDraftNameLengthRule rule = new PolicyBreachDraftNameLengthRule(86400);
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
