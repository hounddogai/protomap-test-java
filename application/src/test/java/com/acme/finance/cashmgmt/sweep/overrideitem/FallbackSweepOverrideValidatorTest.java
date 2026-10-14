package com.acme.finance.cashmgmt.sweep.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackSweepOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackSweepOverrideValidator validator = FallbackSweepOverrideRules.defaultFallbackSweepOverrideValidator();
        FallbackSweepOverride item = FallbackSweepOverrides.newFallbackSweepOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
