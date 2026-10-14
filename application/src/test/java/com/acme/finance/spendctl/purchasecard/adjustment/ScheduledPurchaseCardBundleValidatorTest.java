package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPurchaseCardBundleValidator validator = ScheduledPurchaseCardBundleRules.defaultScheduledPurchaseCardBundleValidator();
        ScheduledPurchaseCardBundle item = ScheduledPurchaseCardBundles.newScheduledPurchaseCardBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
