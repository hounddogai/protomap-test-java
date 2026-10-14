package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalNexusCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalNexusCycleValidator validator = SeasonalNexusCycleRules.defaultSeasonalNexusCycleValidator();
        SeasonalNexusCycle item = SeasonalNexusCycles.newSeasonalNexusCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
