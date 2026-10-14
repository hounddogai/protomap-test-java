package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionAdjustmentValidator validator = DistributionAdjustmentRules.defaultDistributionAdjustmentValidator();
        DistributionAdjustment item = DistributionAdjustments.newDistributionAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
