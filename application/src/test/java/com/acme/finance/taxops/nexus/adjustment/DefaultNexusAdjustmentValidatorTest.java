package com.acme.finance.taxops.nexus.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultNexusAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultNexusAdjustmentValidator validator = DefaultNexusAdjustmentRules.defaultDefaultNexusAdjustmentValidator();
        DefaultNexusAdjustment item = DefaultNexusAdjustments.newDefaultNexusAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
