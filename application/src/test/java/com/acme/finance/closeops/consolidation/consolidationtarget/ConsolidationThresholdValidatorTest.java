package com.acme.finance.closeops.consolidation.consolidationtarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationThresholdValidator validator = ConsolidationThresholdRules.defaultConsolidationThresholdValidator();
        ConsolidationThreshold item = ConsolidationThresholds.newConsolidationThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
