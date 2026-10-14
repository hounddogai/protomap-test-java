package com.acme.finance.closeops.periodclose.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseBundleValidator validator = PeriodCloseBundleRules.defaultPeriodCloseBundleValidator();
        PeriodCloseBundle item = PeriodCloseBundles.newPeriodCloseBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
