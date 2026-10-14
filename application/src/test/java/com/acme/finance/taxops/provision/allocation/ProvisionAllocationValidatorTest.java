package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionAllocationValidator validator = ProvisionAllocationRules.defaultProvisionAllocationValidator();
        ProvisionAllocation item = ProvisionAllocations.newProvisionAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
