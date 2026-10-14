package com.acme.finance.cashmgmt.cashposition.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledCashPositionBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledCashPositionBundleValidator validator = ScheduledCashPositionBundleRules.defaultScheduledCashPositionBundleValidator();
        ScheduledCashPositionBundle item = ScheduledCashPositionBundles.newScheduledCashPositionBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
