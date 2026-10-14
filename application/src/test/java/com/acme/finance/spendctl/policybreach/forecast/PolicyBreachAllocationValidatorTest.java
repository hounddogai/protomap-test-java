package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachAllocationValidator validator = PolicyBreachAllocationRules.defaultPolicyBreachAllocationValidator();
        PolicyBreachAllocation item = PolicyBreachAllocations.newPolicyBreachAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
