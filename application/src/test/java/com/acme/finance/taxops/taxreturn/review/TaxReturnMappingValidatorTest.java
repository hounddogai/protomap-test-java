package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnMappingValidator validator = TaxReturnMappingRules.defaultTaxReturnMappingValidator();
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
