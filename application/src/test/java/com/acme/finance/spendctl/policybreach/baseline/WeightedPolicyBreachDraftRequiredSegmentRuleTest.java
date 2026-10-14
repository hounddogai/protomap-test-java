package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedPolicyBreachDraftRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        WeightedPolicyBreachDraftRequiredSegmentRule rule = new WeightedPolicyBreachDraftRequiredSegmentRule("weighted policy breach draft needs an entry");
        WeightedPolicyBreachDraft item = WeightedPolicyBreachDrafts.newWeightedPolicyBreachDraft("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
