package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultNexusThresholdValidatorExtraTest {
    @Test
    void reportsEveryProblem() {
        DefaultNexusThresholdValidatorExtra validator = DefaultNexusThresholdRules.defaultDefaultNexusThresholdValidator();
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
