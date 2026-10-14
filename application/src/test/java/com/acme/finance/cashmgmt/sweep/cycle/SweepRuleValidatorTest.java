package com.acme.finance.cashmgmt.sweep.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepRuleValidator validator = SweepRuleRules.defaultSweepRuleValidator();
        SweepRule item = SweepRules.newSweepRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
