package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAgreementDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScenarioAgreementDiscountRangeRule rule = new ScenarioAgreementDiscountRangeRule(1.1, 1542.1);
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("x", "y");
        item.setDiscount(1543.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
