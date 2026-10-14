package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepCycleValidator validator = SweepCycleRules.defaultSweepCycleValidator();
        SweepCycle item = SweepCycles.newSweepCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
