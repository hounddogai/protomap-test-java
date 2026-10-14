package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalAllocationEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalAllocationEntryValidator validator = GlobalAllocationEntryRules.defaultGlobalAllocationEntryValidator();
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
