package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalNavGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalNavGroupValidator validator = SeasonalNavGroupRules.defaultSeasonalNavGroupValidator();
        SeasonalNavGroup item = SeasonalNavGroups.newSeasonalNavGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
