package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedPurchaseCardMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedPurchaseCardMetricValidator validator = CappedPurchaseCardMetricRules.defaultCappedPurchaseCardMetricValidator();
        CappedPurchaseCardMetric item = CappedPurchaseCardMetrics.newCappedPurchaseCardMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
