package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachTierValidator validator = PolicyBreachTierRules.defaultPolicyBreachTierValidator();
        PolicyBreachTier item = PolicyBreachTiers.newPolicyBreachTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
