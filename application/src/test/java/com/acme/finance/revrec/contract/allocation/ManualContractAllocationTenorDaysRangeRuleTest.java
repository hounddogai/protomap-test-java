package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualContractAllocationTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        ManualContractAllocationTenorDaysRangeRule rule = new ManualContractAllocationTenorDaysRangeRule(32, 86400);
        ManualContractAllocation item = ManualContractAllocations.newManualContractAllocation("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
