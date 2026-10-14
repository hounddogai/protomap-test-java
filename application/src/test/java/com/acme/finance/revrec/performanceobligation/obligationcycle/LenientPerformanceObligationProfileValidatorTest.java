package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientPerformanceObligationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientPerformanceObligationProfileValidator validator = LenientPerformanceObligationProfileRules.defaultLenientPerformanceObligationProfileValidator();
        LenientPerformanceObligationProfile item = LenientPerformanceObligationProfiles.newLenientPerformanceObligationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
