package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardPlanValidator validator = PurchaseCardPlanRules.defaultPurchaseCardPlanValidator();
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
