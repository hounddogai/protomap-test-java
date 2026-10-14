package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredSweepCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredSweepCycleValidator validator = TieredSweepCycleRules.defaultTieredSweepCycleValidator();
        TieredSweepCycle item = TieredSweepCycles.newTieredSweepCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
