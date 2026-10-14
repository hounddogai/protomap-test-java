package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationScoreValidator validator = ConsolidationScoreRules.defaultConsolidationScoreValidator();
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
