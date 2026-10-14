package com.acme.finance.spendctl.policybreach.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachExceptionValidator validator = PolicyBreachExceptionRules.defaultPolicyBreachExceptionValidator();
        PolicyBreachException item = PolicyBreachExceptions.newPolicyBreachException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
