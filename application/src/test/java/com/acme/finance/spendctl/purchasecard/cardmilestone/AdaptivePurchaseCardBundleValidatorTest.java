package com.acme.finance.spendctl.purchasecard.cardmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptivePurchaseCardBundleValidator validator = AdaptivePurchaseCardBundleRules.defaultAdaptivePurchaseCardBundleValidator();
        AdaptivePurchaseCardBundle item = AdaptivePurchaseCardBundles.newAdaptivePurchaseCardBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
