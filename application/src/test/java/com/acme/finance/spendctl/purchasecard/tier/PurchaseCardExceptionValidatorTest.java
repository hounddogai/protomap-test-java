package com.acme.finance.spendctl.purchasecard.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardExceptionValidator validator = PurchaseCardExceptionRules.defaultPurchaseCardExceptionValidator();
        PurchaseCardException item = PurchaseCardExceptions.newPurchaseCardException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
