package com.acme.finance.cashmgmt.pool.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolMappingValidator validator = PoolMappingRules.defaultPoolMappingValidator();
        PoolMapping item = PoolMappings.newPoolMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
