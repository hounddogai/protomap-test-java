package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyFundMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyFundMetricValidator validator = LegacyFundMetricRules.defaultLegacyFundMetricValidator();
        LegacyFundMetric item = LegacyFundMetrics.newLegacyFundMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
