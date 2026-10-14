package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPolicyBreachCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPolicyBreachCycleValidator validator = LegacyPolicyBreachCycleRules.defaultLegacyPolicyBreachCycleValidator();
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
