package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DriverProposalRequiredCodeRule rule = new DriverProposalRequiredCodeRule("driver proposal needs this field");
        DriverProposal item = DriverProposals.newDriverProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
