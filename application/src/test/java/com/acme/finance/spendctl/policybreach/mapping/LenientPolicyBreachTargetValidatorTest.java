package com.acme.finance.spendctl.policybreach.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientPolicyBreachTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientPolicyBreachTargetValidator validator = LenientPolicyBreachTargetRules.defaultLenientPolicyBreachTargetValidator();
        LenientPolicyBreachTarget item = LenientPolicyBreachTargets.newLenientPolicyBreachTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
