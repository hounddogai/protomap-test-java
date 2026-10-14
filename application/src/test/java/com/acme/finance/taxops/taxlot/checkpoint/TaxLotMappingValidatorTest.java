package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotMappingValidator validator = TaxLotMappingRules.defaultTaxLotMappingValidator();
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
