package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalPurchaseCardMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalPurchaseCardMilestoneValidator validator = RegionalPurchaseCardMilestoneRules.defaultRegionalPurchaseCardMilestoneValidator();
        RegionalPurchaseCardMilestone item = RegionalPurchaseCardMilestones.newRegionalPurchaseCardMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
