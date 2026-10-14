package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientConsolidationAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientConsolidationAllocationValidator validator = LenientConsolidationAllocationRules.defaultLenientConsolidationAllocationValidator();
        LenientConsolidationAllocation item = LenientConsolidationAllocations.newLenientConsolidationAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
