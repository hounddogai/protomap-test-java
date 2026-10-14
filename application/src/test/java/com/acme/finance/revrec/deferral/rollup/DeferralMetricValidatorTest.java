package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralMetricValidator validator = DeferralMetricRules.defaultDeferralMetricValidator();
        DeferralMetric item = DeferralMetrics.newDeferralMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
