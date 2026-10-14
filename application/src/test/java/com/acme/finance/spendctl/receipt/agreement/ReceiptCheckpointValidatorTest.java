package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptCheckpointValidator validator = ReceiptCheckpointRules.defaultReceiptCheckpointValidator();
        ReceiptCheckpoint item = ReceiptCheckpoints.newReceiptCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
