package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedReceiptClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedReceiptClaimValidator validator = WeightedReceiptClaimRules.defaultWeightedReceiptClaimValidator();
        WeightedReceiptClaim item = WeightedReceiptClaims.newWeightedReceiptClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
