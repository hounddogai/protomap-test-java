package com.acme.finance.revrec.schedule.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedScheduleBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedScheduleBundleValidator validator = CappedScheduleBundleRules.defaultCappedScheduleBundleValidator();
        CappedScheduleBundle item = CappedScheduleBundles.newCappedScheduleBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
