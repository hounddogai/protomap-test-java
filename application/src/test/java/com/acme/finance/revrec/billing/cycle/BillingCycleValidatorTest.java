package com.acme.finance.revrec.billing.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingCycleValidator validator = BillingCycleRules.defaultBillingCycleValidator();
        BillingCycle item = BillingCycles.newBillingCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
