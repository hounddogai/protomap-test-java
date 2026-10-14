package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ContractAllocationCodeLengthRule rule = new ContractAllocationCodeLengthRule(120);
        ContractAllocation item = ContractAllocations.newContractAllocation("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
