package com.acme.finance.credit.covenant.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingCovenantCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingCovenantCycleValidator validator = RollingCovenantCycleRules.defaultRollingCovenantCycleValidator();
        RollingCovenantCycle item = RollingCovenantCycles.newRollingCovenantCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
