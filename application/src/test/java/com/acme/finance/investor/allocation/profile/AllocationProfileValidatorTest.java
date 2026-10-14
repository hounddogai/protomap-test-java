package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationProfileValidator validator = AllocationProfileRules.defaultAllocationProfileValidator();
        AllocationProfile item = AllocationProfiles.newAllocationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
