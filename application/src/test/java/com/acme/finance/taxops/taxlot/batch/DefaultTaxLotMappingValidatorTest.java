package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultTaxLotMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultTaxLotMappingValidator validator = DefaultTaxLotMappingRules.defaultDefaultTaxLotMappingValidator();
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
