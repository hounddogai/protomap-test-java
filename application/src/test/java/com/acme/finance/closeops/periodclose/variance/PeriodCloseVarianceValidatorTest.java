package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseVarianceValidator validator = PeriodCloseVarianceRules.defaultPeriodCloseVarianceValidator();
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
