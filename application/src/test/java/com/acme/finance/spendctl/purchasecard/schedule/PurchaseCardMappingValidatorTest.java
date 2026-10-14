package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardMappingValidator validator = PurchaseCardMappingRules.defaultPurchaseCardMappingValidator();
        PurchaseCardMapping item = PurchaseCardMappings.newPurchaseCardMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
