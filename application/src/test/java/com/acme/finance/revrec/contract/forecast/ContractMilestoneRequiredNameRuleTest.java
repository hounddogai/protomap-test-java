package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractMilestoneRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ContractMilestoneRequiredNameRule rule = new ContractMilestoneRequiredNameRule("contract milestone needs an entry");
        ContractMilestone item = ContractMilestones.newContractMilestone("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
