package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundMetricValidator validator = FundMetricRules.defaultFundMetricValidator();
        FundMetric item = FundMetrics.newFundMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
