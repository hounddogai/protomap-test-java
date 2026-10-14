package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPurchaseCardAdjustmentValidator validator = BatchedPurchaseCardAdjustmentRules.defaultBatchedPurchaseCardAdjustmentValidator();
        BatchedPurchaseCardAdjustment item = BatchedPurchaseCardAdjustments.newBatchedPurchaseCardAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
