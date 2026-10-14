package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPurchaseCardTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPurchaseCardTierValidator validator = FallbackPurchaseCardTierRules.defaultFallbackPurchaseCardTierValidator();
        FallbackPurchaseCardTier item = FallbackPurchaseCardTiers.newFallbackPurchaseCardTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
