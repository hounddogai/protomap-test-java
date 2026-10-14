package com.acme.finance.regreport.validation.validationrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalValidationVarianceRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        RegionalValidationVarianceRequiredContactEmailRule rule = new RegionalValidationVarianceRequiredContactEmailRule("regional validation variance needs an entry");
        RegionalValidationVariance item = RegionalValidationVariances.newRegionalValidationVariance("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
