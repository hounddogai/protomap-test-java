package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CreditLineAssignmentRequiredTitleRule rule = new CreditLineAssignmentRequiredTitleRule("credit line assignment needs this field");
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
