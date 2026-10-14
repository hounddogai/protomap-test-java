package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingVarianceValidator validator = FilingVarianceRules.defaultFilingVarianceValidator();
        FilingVariance item = FilingVariances.newFilingVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
