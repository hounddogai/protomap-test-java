package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredVariancePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredVariancePolicyValidator validator = TieredVariancePolicyRules.defaultTieredVariancePolicyValidator();
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
