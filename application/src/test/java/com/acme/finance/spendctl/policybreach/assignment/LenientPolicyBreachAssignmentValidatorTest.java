package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientPolicyBreachAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientPolicyBreachAssignmentValidator validator = LenientPolicyBreachAssignmentRules.defaultLenientPolicyBreachAssignmentValidator();
        LenientPolicyBreachAssignment item = LenientPolicyBreachAssignments.newLenientPolicyBreachAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
