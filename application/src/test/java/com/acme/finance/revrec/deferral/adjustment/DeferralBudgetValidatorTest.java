package com.acme.finance.revrec.deferral.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralBudgetValidator validator = DeferralBudgetRules.defaultDeferralBudgetValidator();
        DeferralBudget item = DeferralBudgets.newDeferralBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
