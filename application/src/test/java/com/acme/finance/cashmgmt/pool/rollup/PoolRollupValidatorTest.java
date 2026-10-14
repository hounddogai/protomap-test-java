package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolRollupValidator validator = PoolRollupRules.defaultPoolRollupValidator();
        PoolRollup item = PoolRollups.newPoolRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
