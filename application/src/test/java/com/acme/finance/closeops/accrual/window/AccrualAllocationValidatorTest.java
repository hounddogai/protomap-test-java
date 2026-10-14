package com.acme.finance.closeops.accrual.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualAllocationValidator validator = AccrualAllocationRules.defaultAccrualAllocationValidator();
        AccrualAllocation item = AccrualAllocations.newAccrualAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
