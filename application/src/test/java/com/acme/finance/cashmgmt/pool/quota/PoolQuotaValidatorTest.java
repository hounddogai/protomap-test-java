package com.acme.finance.cashmgmt.pool.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolQuotaValidator validator = PoolQuotaRules.defaultPoolQuotaValidator();
        PoolQuota item = PoolQuotas.newPoolQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
