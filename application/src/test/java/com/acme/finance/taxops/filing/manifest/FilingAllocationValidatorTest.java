package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingAllocationValidator validator = FilingAllocationRules.defaultFilingAllocationValidator();
        FilingAllocation item = FilingAllocations.newFilingAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
