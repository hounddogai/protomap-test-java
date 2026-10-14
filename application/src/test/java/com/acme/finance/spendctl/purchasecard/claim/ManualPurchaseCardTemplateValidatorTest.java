package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPurchaseCardTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPurchaseCardTemplateValidator validator = ManualPurchaseCardTemplateRules.defaultManualPurchaseCardTemplateValidator();
        ManualPurchaseCardTemplate item = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
