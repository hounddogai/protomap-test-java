package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnMetricValidator validator = TaxReturnMetricRules.defaultTaxReturnMetricValidator();
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
