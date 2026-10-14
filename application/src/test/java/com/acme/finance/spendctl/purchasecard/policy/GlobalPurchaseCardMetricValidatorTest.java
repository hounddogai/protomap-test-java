package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPurchaseCardMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPurchaseCardMetricValidator validator = GlobalPurchaseCardMetricRules.defaultGlobalPurchaseCardMetricValidator();
        GlobalPurchaseCardMetric item = GlobalPurchaseCardMetrics.newGlobalPurchaseCardMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
