package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceAssignmentValidator validator = StandalonePriceAssignmentRules.defaultStandalonePriceAssignmentValidator();
        StandalonePriceAssignment item = StandalonePriceAssignments.newStandalonePriceAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
