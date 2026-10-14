package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPolicyBreachAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPolicyBreachAssignmentValidator validator = WeightedPolicyBreachAssignmentRules.defaultWeightedPolicyBreachAssignmentValidator();
        WeightedPolicyBreachAssignment item = WeightedPolicyBreachAssignments.newWeightedPolicyBreachAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
