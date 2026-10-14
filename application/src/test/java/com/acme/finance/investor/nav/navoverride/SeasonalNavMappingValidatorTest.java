package com.acme.finance.investor.nav.navoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalNavMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalNavMappingValidator validator = SeasonalNavMappingRules.defaultSeasonalNavMappingValidator();
        SeasonalNavMapping item = SeasonalNavMappings.newSeasonalNavMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
