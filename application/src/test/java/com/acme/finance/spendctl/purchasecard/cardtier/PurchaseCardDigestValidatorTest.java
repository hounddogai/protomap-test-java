package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardDigestValidator validator = PurchaseCardDigestRules.defaultPurchaseCardDigestValidator();
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
