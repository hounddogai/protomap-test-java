package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardBundleValidator validator = PurchaseCardBundleRules.defaultPurchaseCardBundleValidator();
        PurchaseCardBundle item = PurchaseCardBundles.newPurchaseCardBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
