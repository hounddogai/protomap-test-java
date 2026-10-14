package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractAllocationBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ContractAllocationBudgetRangeRule rule = new ContractAllocationBudgetRangeRule(5.5, 3989.9);
        ContractAllocation item = ContractAllocations.newContractAllocation("x", "y");
        item.setBudget(3991.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
