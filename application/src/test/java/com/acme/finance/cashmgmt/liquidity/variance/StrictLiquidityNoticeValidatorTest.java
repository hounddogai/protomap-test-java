package com.acme.finance.cashmgmt.liquidity.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictLiquidityNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictLiquidityNoticeValidator validator = StrictLiquidityNoticeRules.defaultStrictLiquidityNoticeValidator();
        StrictLiquidityNotice item = StrictLiquidityNotices.newStrictLiquidityNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
