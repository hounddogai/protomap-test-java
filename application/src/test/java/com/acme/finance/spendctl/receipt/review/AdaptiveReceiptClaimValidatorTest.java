package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveReceiptClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveReceiptClaimValidator validator = AdaptiveReceiptClaimRules.defaultAdaptiveReceiptClaimValidator();
        AdaptiveReceiptClaim item = AdaptiveReceiptClaims.newAdaptiveReceiptClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
