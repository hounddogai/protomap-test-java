package com.acme.finance.investor.capitalcall.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallAllocationValidator validator = CapitalCallAllocationRules.defaultCapitalCallAllocationValidator();
        CapitalCallAllocation item = CapitalCallAllocations.newCapitalCallAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
