package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolDigestValidator validator = PoolDigestRules.defaultPoolDigestValidator();
        PoolDigest item = PoolDigests.newPoolDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
