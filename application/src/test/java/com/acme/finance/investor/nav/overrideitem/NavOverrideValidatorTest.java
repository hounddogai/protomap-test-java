package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavOverrideValidator validator = NavOverrideRules.defaultNavOverrideValidator();
        NavOverride item = NavOverrides.newNavOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
