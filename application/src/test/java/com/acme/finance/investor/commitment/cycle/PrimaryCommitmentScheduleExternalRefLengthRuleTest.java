package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentScheduleExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        PrimaryCommitmentScheduleExternalRefLengthRule rule = new PrimaryCommitmentScheduleExternalRefLengthRule(120);
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("x", "y");
        item.setExternalRef("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
