package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachDraftTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PolicyBreachDraftTitleLengthRule rule = new PolicyBreachDraftTitleLengthRule(120);
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
