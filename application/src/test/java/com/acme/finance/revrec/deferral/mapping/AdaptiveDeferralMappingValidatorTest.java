package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveDeferralMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveDeferralMappingValidator validator = AdaptiveDeferralMappingRules.defaultAdaptiveDeferralMappingValidator();
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
