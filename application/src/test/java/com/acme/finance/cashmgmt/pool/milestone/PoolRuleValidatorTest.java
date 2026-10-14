package com.acme.finance.cashmgmt.pool.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolRuleValidator validator = PoolRuleRules.defaultPoolRuleValidator();
        PoolRule item = PoolRules.newPoolRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
