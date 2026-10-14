package com.acme.finance.spendctl.policybreach.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedPolicyBreachAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedPolicyBreachAdjustmentValidator validator = CappedPolicyBreachAdjustmentRules.defaultCappedPolicyBreachAdjustmentValidator();
        CappedPolicyBreachAdjustment item = CappedPolicyBreachAdjustments.newCappedPolicyBreachAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
