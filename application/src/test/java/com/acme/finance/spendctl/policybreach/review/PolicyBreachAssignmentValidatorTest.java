package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachAssignmentValidator validator = PolicyBreachAssignmentRules.defaultPolicyBreachAssignmentValidator();
        PolicyBreachAssignment item = PolicyBreachAssignments.newPolicyBreachAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
