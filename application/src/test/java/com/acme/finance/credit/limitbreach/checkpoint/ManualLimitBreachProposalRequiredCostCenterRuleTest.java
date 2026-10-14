package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLimitBreachProposalRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ManualLimitBreachProposalRequiredCostCenterRule rule = new ManualLimitBreachProposalRequiredCostCenterRule("manual limit breach proposal needs this field");
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
