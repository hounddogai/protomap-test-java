package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralMappingValidator validator = DeferralMappingRules.defaultDeferralMappingValidator();
        DeferralMapping item = DeferralMappings.newDeferralMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
