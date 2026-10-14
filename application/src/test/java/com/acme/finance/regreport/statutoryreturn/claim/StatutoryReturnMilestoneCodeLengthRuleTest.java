package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StatutoryReturnMilestoneCodeLengthRule rule = new StatutoryReturnMilestoneCodeLengthRule(3600);
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
