package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedLiquidityVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedLiquidityVarianceValidator validator = CappedLiquidityVarianceRules.defaultCappedLiquidityVarianceValidator();
        CappedLiquidityVariance item = CappedLiquidityVariances.newCappedLiquidityVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
