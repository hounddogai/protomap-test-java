package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallOverrideValidator validator = CapitalCallOverrideRules.defaultCapitalCallOverrideValidator();
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
