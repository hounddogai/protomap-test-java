package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionMilestoneEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        DistributionMilestoneEntityCodeLengthRule rule = new DistributionMilestoneEntityCodeLengthRule(80);
        DistributionMilestone item = DistributionMilestones.newDistributionMilestone("x", "y");
        item.setEntityCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
