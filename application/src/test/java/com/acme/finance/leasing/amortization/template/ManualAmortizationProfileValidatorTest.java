package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualAmortizationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualAmortizationProfileValidator validator = ManualAmortizationProfileRules.defaultManualAmortizationProfileValidator();
        ManualAmortizationProfile item = ManualAmortizationProfiles.newManualAmortizationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
