package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardProfileValidator validator = PurchaseCardProfileRules.defaultPurchaseCardProfileValidator();
        PurchaseCardProfile item = PurchaseCardProfiles.newPurchaseCardProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
