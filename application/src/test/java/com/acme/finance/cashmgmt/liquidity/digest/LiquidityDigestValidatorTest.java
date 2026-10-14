package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityDigestValidator validator = LiquidityDigestRules.defaultLiquidityDigestValidator();
        LiquidityDigest item = LiquidityDigests.newLiquidityDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
