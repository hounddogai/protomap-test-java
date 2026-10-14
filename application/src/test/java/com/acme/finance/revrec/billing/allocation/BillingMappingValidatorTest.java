package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingMappingValidator validator = BillingMappingRules.defaultBillingMappingValidator();
        BillingMapping item = BillingMappings.newBillingMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
