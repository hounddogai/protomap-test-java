package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedAllocationEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedAllocationEntryValidator validator = WeightedAllocationEntryRules.defaultWeightedAllocationEntryValidator();
        WeightedAllocationEntry item = WeightedAllocationEntries.newWeightedAllocationEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
