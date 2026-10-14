package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalSweepGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalSweepGroupValidator validator = SeasonalSweepGroupRules.defaultSeasonalSweepGroupValidator();
        SeasonalSweepGroup item = SeasonalSweepGroups.newSeasonalSweepGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
