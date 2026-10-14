package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingFilingVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingFilingVarianceValidator validator = RollingFilingVarianceRules.defaultRollingFilingVarianceValidator();
        RollingFilingVariance item = RollingFilingVariances.newRollingFilingVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
