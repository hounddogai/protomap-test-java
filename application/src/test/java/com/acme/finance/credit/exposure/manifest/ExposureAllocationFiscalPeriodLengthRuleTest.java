package com.acme.finance.credit.exposure.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureAllocationFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        ExposureAllocationFiscalPeriodLengthRule rule = new ExposureAllocationFiscalPeriodLengthRule(80);
        ExposureAllocation item = ExposureAllocations.newExposureAllocation("x", "y");
        item.setFiscalPeriod("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
