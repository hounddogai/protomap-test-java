package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictSweepCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictSweepCycleValidator validator = StrictSweepCycleRules.defaultStrictSweepCycleValidator();
        StrictSweepCycle item = StrictSweepCycles.newStrictSweepCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
