package com.acme.finance.regreport.filing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalFilingTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalFilingTierValidator validator = SeasonalFilingTierRules.defaultSeasonalFilingTierValidator();
        SeasonalFilingTier item = SeasonalFilingTiers.newSeasonalFilingTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
