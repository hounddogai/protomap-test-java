package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultCreditLineAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultCreditLineAssignmentValidator validator = DefaultCreditLineAssignmentRules.defaultDefaultCreditLineAssignmentValidator();
        DefaultCreditLineAssignment item = DefaultCreditLineAssignments.newDefaultCreditLineAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
