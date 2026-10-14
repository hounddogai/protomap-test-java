package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureAllocationRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        ExposureAllocationRequiredContactEmailRule rule = new ExposureAllocationRequiredContactEmailRule("exposure allocation needs an entry");
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
