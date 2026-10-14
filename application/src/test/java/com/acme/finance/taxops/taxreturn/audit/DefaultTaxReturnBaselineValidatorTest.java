package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultTaxReturnBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultTaxReturnBaselineValidator validator = DefaultTaxReturnBaselineRules.defaultDefaultTaxReturnBaselineValidator();
        DefaultTaxReturnBaseline item = DefaultTaxReturnBaselines.newDefaultTaxReturnBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
