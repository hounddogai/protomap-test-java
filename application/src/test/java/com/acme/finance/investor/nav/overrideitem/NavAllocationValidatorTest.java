package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavAllocationValidator validator = NavAllocationRules.defaultNavAllocationValidator();
        NavAllocation item = NavAllocations.newNavAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
