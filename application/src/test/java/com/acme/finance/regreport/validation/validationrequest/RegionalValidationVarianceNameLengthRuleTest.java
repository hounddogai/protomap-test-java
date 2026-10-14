package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalValidationVarianceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalValidationVarianceNameLengthRule rule = new RegionalValidationVarianceNameLengthRule(120);
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
