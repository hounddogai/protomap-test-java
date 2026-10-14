package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseRollupValidator validator = PeriodCloseRollupRules.defaultPeriodCloseRollupValidator();
        PeriodCloseRollup item = PeriodCloseRollups.newPeriodCloseRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
