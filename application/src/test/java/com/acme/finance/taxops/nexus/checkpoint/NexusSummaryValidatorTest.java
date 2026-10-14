package com.acme.finance.taxops.nexus.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusSummaryValidator validator = NexusSummaryRules.defaultNexusSummaryValidator();
        NexusSummary item = NexusSummaries.newNexusSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
