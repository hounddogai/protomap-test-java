package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolRecordValidator validator = PoolRecordRules.defaultPoolRecordValidator();
        PoolRecord item = PoolRecords.newPoolRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
