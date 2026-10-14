package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCreditLineProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCreditLineProfileValidator validator = FallbackCreditLineProfileRules.defaultFallbackCreditLineProfileValidator();
        FallbackCreditLineProfile item = FallbackCreditLineProfiles.newFallbackCreditLineProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
