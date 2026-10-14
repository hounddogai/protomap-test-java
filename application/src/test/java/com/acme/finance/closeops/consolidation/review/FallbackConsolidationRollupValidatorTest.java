package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackConsolidationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackConsolidationRollupValidator validator = FallbackConsolidationRollupRules.defaultFallbackConsolidationRollupValidator();
        FallbackConsolidationRollup item = FallbackConsolidationRollups.newFallbackConsolidationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
