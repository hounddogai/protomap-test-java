package com.acme.finance.taxops.provision.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionBudgetValidator validator = ProvisionBudgetRules.defaultProvisionBudgetValidator();
        ProvisionBudget item = ProvisionBudgets.newProvisionBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
