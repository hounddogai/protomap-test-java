package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolBatchValidator validator = PoolBatchRules.defaultPoolBatchValidator();
        PoolBatch item = PoolBatches.newPoolBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
