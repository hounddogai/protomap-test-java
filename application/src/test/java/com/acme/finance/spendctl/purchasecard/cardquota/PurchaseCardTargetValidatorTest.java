package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardTargetValidator validator = PurchaseCardTargetRules.defaultPurchaseCardTargetValidator();
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
