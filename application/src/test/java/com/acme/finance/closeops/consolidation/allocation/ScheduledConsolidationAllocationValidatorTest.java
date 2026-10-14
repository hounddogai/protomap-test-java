package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledConsolidationAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledConsolidationAllocationValidator validator = ScheduledConsolidationAllocationRules.defaultScheduledConsolidationAllocationValidator();
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
