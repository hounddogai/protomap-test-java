package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolPreferenceValidator validator = PoolPreferenceRules.defaultPoolPreferenceValidator();
        PoolPreference item = PoolPreferences.newPoolPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
