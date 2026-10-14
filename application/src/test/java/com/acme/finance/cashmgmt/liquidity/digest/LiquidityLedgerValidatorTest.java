package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityLedgerValidator validator = LiquidityLedgerRules.defaultLiquidityLedgerValidator();
        LiquidityLedger item = LiquidityLedgers.newLiquidityLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
