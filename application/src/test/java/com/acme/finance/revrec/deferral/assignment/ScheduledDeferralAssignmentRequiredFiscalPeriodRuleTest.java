package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledDeferralAssignmentRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        ScheduledDeferralAssignmentRequiredFiscalPeriodRule rule = new ScheduledDeferralAssignmentRequiredFiscalPeriodRule("scheduled deferral assignment needs an entry");
        ScheduledDeferralAssignment item = ScheduledDeferralAssignments.newScheduledDeferralAssignment("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
