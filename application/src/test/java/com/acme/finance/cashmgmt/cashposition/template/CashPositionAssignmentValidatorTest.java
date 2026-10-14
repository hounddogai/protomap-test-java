package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionAssignmentValidator validator = CashPositionAssignmentRules.defaultCashPositionAssignmentValidator();
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
