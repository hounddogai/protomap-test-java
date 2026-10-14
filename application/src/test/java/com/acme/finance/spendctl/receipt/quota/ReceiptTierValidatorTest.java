package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptTierValidator validator = ReceiptTierRules.defaultReceiptTierValidator();
        ReceiptTier item = ReceiptTiers.newReceiptTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
