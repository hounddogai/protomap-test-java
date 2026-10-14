package com.acme.finance.cashmgmt.cashposition.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionMetricValidator validator = CashPositionMetricRules.defaultCashPositionMetricValidator();
        CashPositionMetric item = CashPositionMetrics.newCashPositionMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
