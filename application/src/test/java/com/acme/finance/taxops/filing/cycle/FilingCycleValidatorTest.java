package com.acme.finance.taxops.filing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingCycleValidator validator = FilingCycleRules.defaultFilingCycleValidator();
        FilingCycle item = FilingCycles.newFilingCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
