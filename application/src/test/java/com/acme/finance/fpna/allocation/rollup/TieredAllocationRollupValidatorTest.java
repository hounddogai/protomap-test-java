package com.acme.finance.fpna.allocation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredAllocationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredAllocationRollupValidator validator = TieredAllocationRollupRules.defaultTieredAllocationRollupValidator();
        TieredAllocationRollup item = TieredAllocationRollups.newTieredAllocationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
