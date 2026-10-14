package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualContractAllocationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualContractAllocationRequiredTitleRule rule = new ManualContractAllocationRequiredTitleRule("manual contract allocation needs an entry");
        ManualContractAllocation item = ManualContractAllocations.newManualContractAllocation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
