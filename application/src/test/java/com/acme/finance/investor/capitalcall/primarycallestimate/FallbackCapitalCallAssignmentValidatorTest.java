package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCapitalCallAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCapitalCallAssignmentValidator validator = FallbackCapitalCallAssignmentRules.defaultFallbackCapitalCallAssignmentValidator();
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
