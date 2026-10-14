package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLimitBreachAgreementCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ManualLimitBreachAgreementCapacityRangeRule rule = new ManualLimitBreachAgreementCapacityRangeRule(1000, 3600);
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
