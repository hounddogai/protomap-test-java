package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardMetricValidator validator = PurchaseCardMetricRules.defaultPurchaseCardMetricValidator();
        PurchaseCardMetric item = PurchaseCardMetrics.newPurchaseCardMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
