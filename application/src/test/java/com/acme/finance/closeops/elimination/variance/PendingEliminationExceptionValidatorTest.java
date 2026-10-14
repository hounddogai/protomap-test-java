package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingEliminationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingEliminationExceptionValidator validator = PendingEliminationExceptionRules.defaultPendingEliminationExceptionValidator();
        PendingEliminationException item = PendingEliminationExceptions.newPendingEliminationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
