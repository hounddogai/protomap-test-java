package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAgreementMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ScenarioAgreementMinimumRangeRule rule = new ScenarioAgreementMinimumRangeRule(7.1, 2501.4);
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("x", "y");
        item.setMinimum(2502.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
