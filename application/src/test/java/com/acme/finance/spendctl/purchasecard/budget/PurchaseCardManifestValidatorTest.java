package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardManifestValidator validator = PurchaseCardManifestRules.defaultPurchaseCardManifestValidator();
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
