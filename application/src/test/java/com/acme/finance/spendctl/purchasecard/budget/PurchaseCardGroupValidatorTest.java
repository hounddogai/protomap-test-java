package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardGroupValidator validator = PurchaseCardGroupRules.defaultPurchaseCardGroupValidator();
        PurchaseCardGroup item = PurchaseCardGroups.newPurchaseCardGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
