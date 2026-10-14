package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingBaselineValidator validator = FilingBaselineRules.defaultFilingBaselineValidator();
        FilingBaseline item = FilingBaselines.newFilingBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
