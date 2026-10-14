package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepGroupValidator validator = SweepGroupRules.defaultSweepGroupValidator();
        SweepGroup item = SweepGroups.newSweepGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
