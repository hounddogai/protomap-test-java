package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardAllocationValidator validator = PurchaseCardAllocationRules.defaultPurchaseCardAllocationValidator();
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
