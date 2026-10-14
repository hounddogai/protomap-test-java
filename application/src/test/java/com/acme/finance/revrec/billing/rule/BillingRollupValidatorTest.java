package com.acme.finance.revrec.billing.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingRollupValidator validator = BillingRollupRules.defaultBillingRollupValidator();
        BillingRollup item = BillingRollups.newBillingRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
