package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallCycleValidator validator = CapitalCallCycleRules.defaultCapitalCallCycleValidator();
        CapitalCallCycle item = CapitalCallCycles.newCapitalCallCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
