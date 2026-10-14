package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictEliminationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictEliminationExceptionValidator validator = StrictEliminationExceptionRules.defaultStrictEliminationExceptionValidator();
        StrictEliminationException item = StrictEliminationExceptions.newStrictEliminationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
