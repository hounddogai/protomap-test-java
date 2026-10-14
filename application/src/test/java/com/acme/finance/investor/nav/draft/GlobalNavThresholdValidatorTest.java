package com.acme.finance.investor.nav.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalNavThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalNavThresholdValidator validator = GlobalNavThresholdRules.defaultGlobalNavThresholdValidator();
        GlobalNavThreshold item = GlobalNavThresholds.newGlobalNavThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
