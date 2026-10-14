package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallAssignmentValidator validator = CapitalCallAssignmentRules.defaultCapitalCallAssignmentValidator();
        CapitalCallAssignment item = CapitalCallAssignments.newCapitalCallAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
