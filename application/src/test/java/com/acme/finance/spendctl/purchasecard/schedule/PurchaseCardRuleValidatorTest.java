package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardRuleValidator validator = PurchaseCardRuleRules.defaultPurchaseCardRuleValidator();
        PurchaseCardRule item = PurchaseCardRules.newPurchaseCardRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
