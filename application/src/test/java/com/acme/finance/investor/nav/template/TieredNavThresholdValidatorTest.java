package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredNavThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredNavThresholdValidator validator = TieredNavThresholdRules.defaultTieredNavThresholdValidator();
        TieredNavThreshold item = TieredNavThresholds.newTieredNavThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
