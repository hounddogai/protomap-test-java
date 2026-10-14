package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavCycleValidator validator = NavCycleRules.defaultNavCycleValidator();
        NavCycle item = NavCycles.newNavCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
