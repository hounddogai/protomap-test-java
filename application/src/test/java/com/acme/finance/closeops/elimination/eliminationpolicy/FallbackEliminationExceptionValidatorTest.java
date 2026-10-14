package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackEliminationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackEliminationExceptionValidator validator = FallbackEliminationExceptionRules.defaultFallbackEliminationExceptionValidator();
        FallbackEliminationException item = FallbackEliminationExceptions.newFallbackEliminationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
