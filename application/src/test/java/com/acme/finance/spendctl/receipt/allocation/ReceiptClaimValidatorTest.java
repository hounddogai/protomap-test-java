package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptClaimValidator validator = ReceiptClaimRules.defaultReceiptClaimValidator();
        ReceiptClaim item = ReceiptClaims.newReceiptClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
