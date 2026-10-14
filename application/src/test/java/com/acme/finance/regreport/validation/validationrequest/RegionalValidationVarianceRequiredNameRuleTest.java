package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalValidationVarianceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalValidationVarianceRequiredNameRule rule = new RegionalValidationVarianceRequiredNameRule("regional validation variance needs an entry");
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
