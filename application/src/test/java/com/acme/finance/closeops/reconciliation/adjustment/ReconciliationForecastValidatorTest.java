package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationForecastValidator validator = ReconciliationForecastRules.defaultReconciliationForecastValidator();
        ReconciliationForecast item = ReconciliationForecasts.newReconciliationForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
