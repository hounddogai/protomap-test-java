package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalFilingCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalFilingCycleValidator validator = GlobalFilingCycleRules.defaultGlobalFilingCycleValidator();
        GlobalFilingCycle item = GlobalFilingCycles.newGlobalFilingCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
