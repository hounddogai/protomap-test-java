package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverProposalLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DriverProposalLabelLengthRule rule = new DriverProposalLabelLengthRule(120);
        DriverProposal item = DriverProposals.newDriverProposal("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
