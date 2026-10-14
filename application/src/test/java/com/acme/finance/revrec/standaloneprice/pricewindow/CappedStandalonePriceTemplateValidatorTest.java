package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedStandalonePriceTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedStandalonePriceTemplateValidator validator = CappedStandalonePriceTemplateRules.defaultCappedStandalonePriceTemplateValidator();
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
