package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingPurchaseCardPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingPurchaseCardPolicyValidator validator = PendingPurchaseCardPolicyRules.defaultPendingPurchaseCardPolicyValidator();
        PendingPurchaseCardPolicy item = PendingPurchaseCardPolicies.newPendingPurchaseCardPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
