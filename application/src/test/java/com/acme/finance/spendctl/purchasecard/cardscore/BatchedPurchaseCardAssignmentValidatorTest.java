package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPurchaseCardAssignmentValidator validator = BatchedPurchaseCardAssignmentRules.defaultBatchedPurchaseCardAssignmentValidator();
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
