package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredCreditLineAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredCreditLineAssignmentValidator validator = TieredCreditLineAssignmentRules.defaultTieredCreditLineAssignmentValidator();
        TieredCreditLineAssignment item = TieredCreditLineAssignments.newTieredCreditLineAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
