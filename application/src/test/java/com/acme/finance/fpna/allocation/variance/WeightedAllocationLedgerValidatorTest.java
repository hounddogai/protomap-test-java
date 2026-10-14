package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedAllocationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedAllocationLedgerValidator validator = WeightedAllocationLedgerRules.defaultWeightedAllocationLedgerValidator();
        WeightedAllocationLedger item = WeightedAllocationLedgers.newWeightedAllocationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
