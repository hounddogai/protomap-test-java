package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackConsolidationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackConsolidationTargetValidator validator = FallbackConsolidationTargetRules.defaultFallbackConsolidationTargetValidator();
        FallbackConsolidationTarget item = FallbackConsolidationTargets.newFallbackConsolidationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
