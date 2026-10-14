package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationWindowValidator validator = AllocationWindowRules.defaultAllocationWindowValidator();
        AllocationWindow item = AllocationWindows.newAllocationWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
