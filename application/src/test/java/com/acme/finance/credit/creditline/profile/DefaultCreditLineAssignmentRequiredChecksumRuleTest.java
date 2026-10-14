package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCreditLineAssignmentRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        DefaultCreditLineAssignmentRequiredChecksumRule rule = new DefaultCreditLineAssignmentRequiredChecksumRule("default credit line assignment needs an entry");
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
