package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FilingAllocationCodeLengthRule rule = new FilingAllocationCodeLengthRule(255);
        FilingAllocation item = FilingAllocations.newFilingAllocation("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
