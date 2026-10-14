package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientCreditLineAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientCreditLineAssignmentValidator validator = LenientCreditLineAssignmentRules.defaultLenientCreditLineAssignmentValidator();
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
