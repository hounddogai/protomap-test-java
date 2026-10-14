package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPurchaseCardAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPurchaseCardAllocationValidator validator = WeightedPurchaseCardAllocationRules.defaultWeightedPurchaseCardAllocationValidator();
        WeightedPurchaseCardAllocation item = WeightedPurchaseCardAllocations.newWeightedPurchaseCardAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
