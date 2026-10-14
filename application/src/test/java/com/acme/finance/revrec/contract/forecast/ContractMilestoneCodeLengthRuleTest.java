package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ContractMilestoneCodeLengthRule rule = new ContractMilestoneCodeLengthRule(120);
        ContractMilestone item = ContractMilestones.newContractMilestone("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
