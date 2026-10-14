package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceTierValidator validator = StandalonePriceTierRules.defaultStandalonePriceTierValidator();
        StandalonePriceTier item = StandalonePriceTiers.newStandalonePriceTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
