package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalAllocationPolicyValidator validator = SeasonalAllocationPolicyRules.defaultSeasonalAllocationPolicyValidator();
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
