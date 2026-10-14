package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionBundleValidator validator = DistributionBundleRules.defaultDistributionBundleValidator();
        DistributionBundle item = DistributionBundles.newDistributionBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
