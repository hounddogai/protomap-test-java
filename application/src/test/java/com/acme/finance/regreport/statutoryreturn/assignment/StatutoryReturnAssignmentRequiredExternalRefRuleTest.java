package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnAssignmentRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        StatutoryReturnAssignmentRequiredExternalRefRule rule = new StatutoryReturnAssignmentRequiredExternalRefRule("statutory return assignment needs this field");
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
