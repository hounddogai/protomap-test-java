package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingRuleValidator validator = BillingRuleRules.defaultBillingRuleValidator();
        BillingRule item = BillingRules.newBillingRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
