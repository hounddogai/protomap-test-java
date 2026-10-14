package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalProvisionExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalProvisionExceptionRequiredCodeRule rule = new RegionalProvisionExceptionRequiredCodeRule("regional provision exception needs this field");
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
