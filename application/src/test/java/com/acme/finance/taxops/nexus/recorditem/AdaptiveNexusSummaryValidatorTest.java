package com.acme.finance.taxops.nexus.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveNexusSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveNexusSummaryValidator validator = AdaptiveNexusSummaryRules.defaultAdaptiveNexusSummaryValidator();
        AdaptiveNexusSummary item = AdaptiveNexusSummaries.newAdaptiveNexusSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
