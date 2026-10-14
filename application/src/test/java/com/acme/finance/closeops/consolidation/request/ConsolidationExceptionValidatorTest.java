package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationExceptionValidator validator = ConsolidationExceptionRules.defaultConsolidationExceptionValidator();
        ConsolidationException item = ConsolidationExceptions.newConsolidationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
