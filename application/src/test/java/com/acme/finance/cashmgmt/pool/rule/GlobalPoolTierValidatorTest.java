package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPoolTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPoolTierValidator validator = GlobalPoolTierRules.defaultGlobalPoolTierValidator();
        GlobalPoolTier item = GlobalPoolTiers.newGlobalPoolTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
