package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCreditLineAssignmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        TieredCreditLineAssignmentContactEmailLengthRule rule = new TieredCreditLineAssignmentContactEmailLengthRule(32);
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("x", "y");
        item.setContactEmail("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
