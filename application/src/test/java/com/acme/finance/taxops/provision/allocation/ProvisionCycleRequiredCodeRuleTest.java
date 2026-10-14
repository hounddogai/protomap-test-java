package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ProvisionCycleRequiredCodeRule rule = new ProvisionCycleRequiredCodeRule("provision cycle needs an entry");
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
