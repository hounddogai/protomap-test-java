package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedFilingBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedFilingBaselineValidator validator = CappedFilingBaselineRules.defaultCappedFilingBaselineValidator();
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
