package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalProvisionExceptionValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        RegionalProvisionExceptionValueDateRangeRule rule = new RegionalProvisionExceptionValueDateRangeRule(64, 64);
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("x", "y");
        item.setValueDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
