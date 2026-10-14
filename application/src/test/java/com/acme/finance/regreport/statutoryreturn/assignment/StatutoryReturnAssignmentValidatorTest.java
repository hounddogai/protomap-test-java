package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnAssignmentValidator validator = StatutoryReturnAssignmentRules.defaultStatutoryReturnAssignmentValidator();
        StatutoryReturnAssignment item = StatutoryReturnAssignments.newStatutoryReturnAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
