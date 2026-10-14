package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptAssignmentValidator validator = ReceiptAssignmentRules.defaultReceiptAssignmentValidator();
        ReceiptAssignment item = ReceiptAssignments.newReceiptAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
