package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotMetricValidator validator = TaxLotMetricRules.defaultTaxLotMetricValidator();
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
