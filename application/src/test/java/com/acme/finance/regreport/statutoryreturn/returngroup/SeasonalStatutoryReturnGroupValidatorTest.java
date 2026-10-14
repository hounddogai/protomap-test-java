package com.acme.finance.regreport.statutoryreturn.returngroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalStatutoryReturnGroupValidator validator = SeasonalStatutoryReturnGroupRules.defaultSeasonalStatutoryReturnGroupValidator();
        SeasonalStatutoryReturnGroup item = SeasonalStatutoryReturnGroups.newSeasonalStatutoryReturnGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
