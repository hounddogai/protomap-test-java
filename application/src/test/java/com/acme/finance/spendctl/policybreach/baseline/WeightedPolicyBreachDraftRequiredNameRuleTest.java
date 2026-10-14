package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPolicyBreachDraftRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WeightedPolicyBreachDraftRequiredNameRule rule = new WeightedPolicyBreachDraftRequiredNameRule("weighted policy breach draft needs a value");
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
