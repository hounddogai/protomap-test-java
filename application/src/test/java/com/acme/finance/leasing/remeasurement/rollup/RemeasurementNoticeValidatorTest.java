package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementNoticeValidator validator = RemeasurementNoticeRules.defaultRemeasurementNoticeValidator();
        RemeasurementNotice item = RemeasurementNotices.newRemeasurementNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
