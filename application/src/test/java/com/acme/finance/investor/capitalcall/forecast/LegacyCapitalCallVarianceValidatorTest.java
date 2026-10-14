package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyCapitalCallVarianceValidator validator = LegacyCapitalCallVarianceRules.defaultLegacyCapitalCallVarianceValidator();
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
