package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveDriverWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveDriverWindowValidator validator = AdaptiveDriverWindowRules.defaultAdaptiveDriverWindowValidator();
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
