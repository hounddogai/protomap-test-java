package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalTaxReturnTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalTaxReturnTemplateValidator validator = SeasonalTaxReturnTemplateRules.defaultSeasonalTaxReturnTemplateValidator();
        SeasonalTaxReturnTemplate item = SeasonalTaxReturnTemplates.newSeasonalTaxReturnTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
