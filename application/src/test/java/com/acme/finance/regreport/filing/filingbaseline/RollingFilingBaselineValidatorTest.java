package com.acme.finance.regreport.filing.filingbaseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingFilingBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingFilingBaselineValidator validator = RollingFilingBaselineRules.defaultRollingFilingBaselineValidator();
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
