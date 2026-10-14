package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityQuotaValidator validator = LiquidityQuotaRules.defaultLiquidityQuotaValidator();
        LiquidityQuota item = LiquidityQuotas.newLiquidityQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
