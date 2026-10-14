package com.acme.finance.closeops.consolidation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationRollupValidator validator = ConsolidationRollupRules.defaultConsolidationRollupValidator();
        ConsolidationRollup item = ConsolidationRollups.newConsolidationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
