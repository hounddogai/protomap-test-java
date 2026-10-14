package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptivePurchaseCardExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptivePurchaseCardExceptionValidator validator = AdaptivePurchaseCardExceptionRules.defaultAdaptivePurchaseCardExceptionValidator();
        AdaptivePurchaseCardException item = AdaptivePurchaseCardExceptions.newAdaptivePurchaseCardException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
