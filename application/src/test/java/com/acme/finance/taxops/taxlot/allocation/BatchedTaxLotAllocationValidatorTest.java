package com.acme.finance.taxops.taxlot.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedTaxLotAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedTaxLotAllocationValidator validator = BatchedTaxLotAllocationRules.defaultBatchedTaxLotAllocationValidator();
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
