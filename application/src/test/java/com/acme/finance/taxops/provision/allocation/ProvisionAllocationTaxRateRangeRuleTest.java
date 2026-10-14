package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionAllocationTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ProvisionAllocationTaxRateRangeRule rule = new ProvisionAllocationTaxRateRangeRule(5.7, 463.3);
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("x", "y");
        item.setTaxRate(464.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
