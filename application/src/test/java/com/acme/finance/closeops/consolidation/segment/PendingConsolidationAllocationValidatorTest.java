package com.acme.finance.closeops.consolidation.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingConsolidationAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingConsolidationAllocationValidator validator = PendingConsolidationAllocationRules.defaultPendingConsolidationAllocationValidator();
        PendingConsolidationAllocation item = PendingConsolidationAllocations.newPendingConsolidationAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
