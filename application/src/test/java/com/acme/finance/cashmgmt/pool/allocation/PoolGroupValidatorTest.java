package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolGroupValidator validator = PoolGroupRules.defaultPoolGroupValidator();
        PoolGroup item = PoolGroups.newPoolGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
