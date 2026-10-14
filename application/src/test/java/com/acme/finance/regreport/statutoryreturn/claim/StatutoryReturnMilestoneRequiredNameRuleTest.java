package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnMilestoneRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        StatutoryReturnMilestoneRequiredNameRule rule = new StatutoryReturnMilestoneRequiredNameRule("statutory return milestone needs this field");
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
