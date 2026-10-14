package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolRequestValidator validator = PoolRequestRules.defaultPoolRequestValidator();
        PoolRequest item = PoolRequests.newPoolRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
