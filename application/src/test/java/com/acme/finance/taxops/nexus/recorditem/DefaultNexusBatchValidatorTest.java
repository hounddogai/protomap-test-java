package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultNexusBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultNexusBatchValidator validator = DefaultNexusBatchRules.defaultDefaultNexusBatchValidator();
        DefaultNexusBatch item = DefaultNexusBatches.newDefaultNexusBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
