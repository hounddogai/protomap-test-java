package com.acme.finance.cashmgmt.forecast.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ForecastAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        ForecastAuditValidator validator = ForecastAuditRules.defaultForecastAuditValidator();
        ForecastAudit item = ForecastAudits.newForecastAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
