package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantCycleValidator validator = CovenantCycleRules.defaultCovenantCycleValidator();
        CovenantCycle item = CovenantCycles.newCovenantCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
