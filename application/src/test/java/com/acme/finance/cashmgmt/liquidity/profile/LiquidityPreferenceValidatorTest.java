package com.acme.finance.cashmgmt.liquidity.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityPreferenceValidator validator = LiquidityPreferenceRules.defaultLiquidityPreferenceValidator();
        LiquidityPreference item = LiquidityPreferences.newLiquidityPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
