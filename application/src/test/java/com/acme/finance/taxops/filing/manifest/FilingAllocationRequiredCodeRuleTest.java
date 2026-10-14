package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FilingAllocationRequiredCodeRule rule = new FilingAllocationRequiredCodeRule("filing allocation needs this field");
        FilingAllocation item = FilingAllocations.newFilingAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
