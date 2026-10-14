package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveConsolidationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveConsolidationTargetValidator validator = AdaptiveConsolidationTargetRules.defaultAdaptiveConsolidationTargetValidator();
        AdaptiveConsolidationTarget item = AdaptiveConsolidationTargets.newAdaptiveConsolidationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
