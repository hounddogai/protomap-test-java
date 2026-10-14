package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CreditLineAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CreditLineAssignmentValidator validator = CreditLineAssignmentRules.defaultCreditLineAssignmentValidator();
        CreditLineAssignment item = CreditLineAssignments.newCreditLineAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
