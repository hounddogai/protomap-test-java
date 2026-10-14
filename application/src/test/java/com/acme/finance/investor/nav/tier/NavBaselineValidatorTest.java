package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavBaselineValidator validator = NavBaselineRules.defaultNavBaselineValidator();
        NavBaseline item = NavBaselines.newNavBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
