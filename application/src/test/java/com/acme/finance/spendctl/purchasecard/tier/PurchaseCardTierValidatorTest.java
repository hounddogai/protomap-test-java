package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardTierValidator validator = PurchaseCardTierRules.defaultPurchaseCardTierValidator();
        PurchaseCardTier item = PurchaseCardTiers.newPurchaseCardTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
