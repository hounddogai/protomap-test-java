package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCreditLineAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredCreditLineAssignmentRequiredCodeRule rule = new TieredCreditLineAssignmentRequiredCodeRule("tiered credit line assignment needs a value");
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
