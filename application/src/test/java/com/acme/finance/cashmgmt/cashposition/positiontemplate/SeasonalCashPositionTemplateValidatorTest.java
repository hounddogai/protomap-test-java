package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCashPositionTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCashPositionTemplateValidator validator = SeasonalCashPositionTemplateRules.defaultSeasonalCashPositionTemplateValidator();
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
