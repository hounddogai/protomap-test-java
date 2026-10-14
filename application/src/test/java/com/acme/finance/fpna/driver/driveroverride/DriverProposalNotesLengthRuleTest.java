package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverProposalNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        DriverProposalNotesLengthRule rule = new DriverProposalNotesLengthRule(86400);
        DriverProposal item = DriverProposals.newDriverProposal("x", "y");
        item.setNotes("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
