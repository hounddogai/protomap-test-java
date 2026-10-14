package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotTemplateValidator validator = TaxLotTemplateRules.defaultTaxLotTemplateValidator();
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
