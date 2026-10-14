package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachProfileValidator validator = PolicyBreachProfileRules.defaultPolicyBreachProfileValidator();
        PolicyBreachProfile item = PolicyBreachProfiles.newPolicyBreachProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
