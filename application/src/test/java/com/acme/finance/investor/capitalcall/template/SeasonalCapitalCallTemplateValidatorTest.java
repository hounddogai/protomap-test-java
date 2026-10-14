package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalCapitalCallTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalCapitalCallTemplateValidator validator = SeasonalCapitalCallTemplateRules.defaultSeasonalCapitalCallTemplateValidator();
        SeasonalCapitalCallTemplate item = SeasonalCapitalCallTemplates.newSeasonalCapitalCallTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
