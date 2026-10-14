package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractAllocationUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ContractAllocationUpdatedAtRangeRule rule = new ContractAllocationUpdatedAtRangeRule(80, 1000);
        ContractAllocation item = ContractAllocations.newContractAllocation("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
