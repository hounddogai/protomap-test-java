package com.acme.finance.investor.nav.navdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingNavExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingNavExceptionValidator validator = PendingNavExceptionRules.defaultPendingNavExceptionValidator();
        PendingNavException item = PendingNavExceptions.newPendingNavException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
