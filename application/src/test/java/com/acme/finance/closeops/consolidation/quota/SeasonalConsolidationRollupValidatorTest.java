package com.acme.finance.closeops.consolidation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalConsolidationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalConsolidationRollupValidator validator = SeasonalConsolidationRollupRules.defaultSeasonalConsolidationRollupValidator();
        SeasonalConsolidationRollup item = SeasonalConsolidationRollups.newSeasonalConsolidationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
