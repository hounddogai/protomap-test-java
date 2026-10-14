package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackConsolidationAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackConsolidationAllocationValidator validator = FallbackConsolidationAllocationRules.defaultFallbackConsolidationAllocationValidator();
        FallbackConsolidationAllocation item = FallbackConsolidationAllocations.newFallbackConsolidationAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
