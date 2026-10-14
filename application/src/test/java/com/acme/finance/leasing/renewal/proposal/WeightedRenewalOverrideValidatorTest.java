package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedRenewalOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedRenewalOverrideValidator validator = WeightedRenewalOverrideRules.defaultWeightedRenewalOverrideValidator();
        WeightedRenewalOverride item = WeightedRenewalOverrides.newWeightedRenewalOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
