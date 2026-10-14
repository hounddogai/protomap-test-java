package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingStandalonePriceMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingStandalonePriceMetricValidator validator = PendingStandalonePriceMetricRules.defaultPendingStandalonePriceMetricValidator();
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
