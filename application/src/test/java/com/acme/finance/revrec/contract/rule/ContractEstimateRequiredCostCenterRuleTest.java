package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractEstimateRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        ContractEstimateRequiredCostCenterRule rule = new ContractEstimateRequiredCostCenterRule("contract estimate needs an entry");
        ContractEstimate item = ContractEstimates.newContractEstimate("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
