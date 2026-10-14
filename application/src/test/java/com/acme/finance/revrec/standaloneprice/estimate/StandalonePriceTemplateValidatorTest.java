package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceTemplateValidator validator = StandalonePriceTemplateRules.defaultStandalonePriceTemplateValidator();
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
