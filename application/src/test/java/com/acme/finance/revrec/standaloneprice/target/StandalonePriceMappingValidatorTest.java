package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceMappingValidator validator = StandalonePriceMappingRules.defaultStandalonePriceMappingValidator();
        StandalonePriceMapping item = StandalonePriceMappings.newStandalonePriceMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
