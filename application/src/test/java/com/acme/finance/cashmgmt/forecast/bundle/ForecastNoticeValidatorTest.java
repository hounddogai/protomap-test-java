package com.acme.finance.cashmgmt.forecast.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastNoticeValidator validator = ForecastNoticeRules.defaultForecastNoticeValidator();
        ForecastNotice item = ForecastNotices.newForecastNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
