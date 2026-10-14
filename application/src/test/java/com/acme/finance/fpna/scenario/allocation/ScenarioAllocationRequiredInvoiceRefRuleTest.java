package com.acme.finance.fpna.scenario.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAllocationRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ScenarioAllocationRequiredInvoiceRefRule rule = new ScenarioAllocationRequiredInvoiceRefRule("scenario allocation needs a value");
        ScenarioAllocation item = ScenarioAllocations.newScenarioAllocation("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
