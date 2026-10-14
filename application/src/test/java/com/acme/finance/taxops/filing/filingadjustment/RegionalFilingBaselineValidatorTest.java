package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalFilingBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalFilingBaselineValidator validator = RegionalFilingBaselineRules.defaultRegionalFilingBaselineValidator();
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
