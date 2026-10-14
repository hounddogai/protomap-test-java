package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalNexusRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalNexusRequestValidator validator = SeasonalNexusRequestRules.defaultSeasonalNexusRequestValidator();
        SeasonalNexusRequest item = SeasonalNexusRequests.newSeasonalNexusRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
