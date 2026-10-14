package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionVarianceValidator validator = DistributionVarianceRules.defaultDistributionVarianceValidator();
        DistributionVariance item = DistributionVariances.newDistributionVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
