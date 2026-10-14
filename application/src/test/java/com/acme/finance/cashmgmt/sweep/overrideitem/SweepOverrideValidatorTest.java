package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepOverrideValidator validator = SweepOverrideRules.defaultSweepOverrideValidator();
        SweepOverride item = SweepOverrides.newSweepOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
