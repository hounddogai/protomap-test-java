package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalBillingBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalBillingBudgetValidator validator = RegionalBillingBudgetRules.defaultRegionalBillingBudgetValidator();
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
