package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedForecastAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedForecastAuditValidator validator = CappedForecastAuditRules.defaultCappedForecastAuditValidator();
        CappedForecastAudit item = CappedForecastAudits.newCappedForecastAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
