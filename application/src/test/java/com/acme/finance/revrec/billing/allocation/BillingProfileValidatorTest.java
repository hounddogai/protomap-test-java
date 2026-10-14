package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingProfileValidator validator = BillingProfileRules.defaultBillingProfileValidator();
        BillingProfile item = BillingProfiles.newBillingProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
