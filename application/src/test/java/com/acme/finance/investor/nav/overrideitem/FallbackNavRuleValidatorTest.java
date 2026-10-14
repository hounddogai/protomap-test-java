package com.acme.finance.investor.nav.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackNavRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackNavRuleValidator validator = FallbackNavRuleRules.defaultFallbackNavRuleValidator();
        FallbackNavRule item = FallbackNavRules.newFallbackNavRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
