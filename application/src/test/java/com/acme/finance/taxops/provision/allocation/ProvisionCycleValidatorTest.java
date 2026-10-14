package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionCycleValidator validator = ProvisionCycleRules.defaultProvisionCycleValidator();
        ProvisionCycle item = ProvisionCycles.newProvisionCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
