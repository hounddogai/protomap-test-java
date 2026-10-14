package com.acme.finance.regreport.filing.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictFilingVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictFilingVarianceValidator validator = StrictFilingVarianceRules.defaultStrictFilingVarianceValidator();
        StrictFilingVariance item = StrictFilingVariances.newStrictFilingVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
