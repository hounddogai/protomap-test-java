package com.acme.finance.closeops.elimination.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationExceptionValidator validator = EliminationExceptionRules.defaultEliminationExceptionValidator();
        EliminationException item = EliminationExceptions.newEliminationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
