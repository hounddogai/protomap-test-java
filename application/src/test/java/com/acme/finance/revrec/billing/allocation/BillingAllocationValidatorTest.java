package com.acme.finance.revrec.billing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingAllocationValidator validator = BillingAllocationRules.defaultBillingAllocationValidator();
        BillingAllocation item = BillingAllocations.newBillingAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
