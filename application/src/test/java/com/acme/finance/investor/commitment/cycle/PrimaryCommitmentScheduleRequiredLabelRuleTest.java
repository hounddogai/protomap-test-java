package com.acme.finance.investor.commitment.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryCommitmentScheduleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimaryCommitmentScheduleRequiredLabelRule rule = new PrimaryCommitmentScheduleRequiredLabelRule("primary commitment schedule needs an entry");
        PrimaryCommitmentSchedule item = PrimaryCommitmentSchedules.newPrimaryCommitmentSchedule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
