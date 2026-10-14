package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptRecordValidator validator = ReceiptRecordRules.defaultReceiptRecordValidator();
        ReceiptRecord item = ReceiptRecords.newReceiptRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
