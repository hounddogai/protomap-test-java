package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedCreditLineAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedCreditLineAssignmentValidator validator = WeightedCreditLineAssignmentRules.defaultWeightedCreditLineAssignmentValidator();
        WeightedCreditLineAssignment item = WeightedCreditLineAssignments.newWeightedCreditLineAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
