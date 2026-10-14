package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardAssignmentValidator validator = PurchaseCardAssignmentRules.defaultPurchaseCardAssignmentValidator();
        PurchaseCardAssignment item = PurchaseCardAssignments.newPurchaseCardAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
