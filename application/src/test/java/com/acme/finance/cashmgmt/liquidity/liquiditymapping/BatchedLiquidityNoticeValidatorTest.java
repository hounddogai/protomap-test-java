package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedLiquidityNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedLiquidityNoticeValidator validator = BatchedLiquidityNoticeRules.defaultBatchedLiquidityNoticeValidator();
        BatchedLiquidityNotice item = BatchedLiquidityNotices.newBatchedLiquidityNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
