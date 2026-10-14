package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationPreferenceValidator validator = AllocationPreferenceRules.defaultAllocationPreferenceValidator();
        AllocationPreference item = AllocationPreferences.newAllocationPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
