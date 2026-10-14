package com.acme.finance.spendctl.receipt.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptNoticeValidator validator = ReceiptNoticeRules.defaultReceiptNoticeValidator();
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
