package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackTemplateAllocationCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        FallbackTemplateAllocationCapacityRangeRule rule = new FallbackTemplateAllocationCapacityRangeRule(80, 1000);
        FallbackTemplateAllocation item = FallbackTemplateAllocations.newFallbackTemplateAllocation("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
