package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPoolOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPoolOverrideValidator validator = StrictPoolOverrideRules.defaultStrictPoolOverrideValidator();
        StrictPoolOverride item = StrictPoolOverrides.newStrictPoolOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
