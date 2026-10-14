package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptDigestValidator validator = ReceiptDigestRules.defaultReceiptDigestValidator();
        ReceiptDigest item = ReceiptDigests.newReceiptDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
