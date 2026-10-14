package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPolicyBreachDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedPolicyBreachDraftRequiredCodeRule rule = new WeightedPolicyBreachDraftRequiredCodeRule("weighted policy breach draft needs an entry");
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
