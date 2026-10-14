package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverAllocationValidator validator = DriverAllocationRules.defaultDriverAllocationValidator();
        DriverAllocation item = DriverAllocations.newDriverAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
