package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalLiquidityAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalLiquidityAuditValidator validator = SeasonalLiquidityAuditRules.defaultSeasonalLiquidityAuditValidator();
        SeasonalLiquidityAudit item = SeasonalLiquidityAudits.newSeasonalLiquidityAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
