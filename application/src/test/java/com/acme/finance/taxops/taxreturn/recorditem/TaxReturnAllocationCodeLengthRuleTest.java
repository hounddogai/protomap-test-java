package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TaxReturnAllocationCodeLengthRule rule = new TaxReturnAllocationCodeLengthRule(120);
        TaxReturnAllocation item = TaxReturnAllocations.newTaxReturnAllocation("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
