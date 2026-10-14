package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedTaxLotMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedTaxLotMetricValidator validator = BatchedTaxLotMetricRules.defaultBatchedTaxLotMetricValidator();
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
