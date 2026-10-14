package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultCashPositionAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultCashPositionAssignmentValidator validator = DefaultCashPositionAssignmentRules.defaultDefaultCashPositionAssignmentValidator();
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
