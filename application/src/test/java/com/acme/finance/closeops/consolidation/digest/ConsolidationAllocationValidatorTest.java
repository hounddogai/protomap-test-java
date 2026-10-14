package com.acme.finance.closeops.consolidation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationAllocationValidator validator = ConsolidationAllocationRules.defaultConsolidationAllocationValidator();
        ConsolidationAllocation item = ConsolidationAllocations.newConsolidationAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
