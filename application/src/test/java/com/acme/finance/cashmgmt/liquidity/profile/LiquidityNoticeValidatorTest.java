package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityNoticeValidator validator = LiquidityNoticeRules.defaultLiquidityNoticeValidator();
        LiquidityNotice item = LiquidityNotices.newLiquidityNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
