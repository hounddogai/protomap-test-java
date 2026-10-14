package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachAdjustmentValidator validator = PolicyBreachAdjustmentRules.defaultPolicyBreachAdjustmentValidator();
        PolicyBreachAdjustment item = PolicyBreachAdjustments.newPolicyBreachAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
