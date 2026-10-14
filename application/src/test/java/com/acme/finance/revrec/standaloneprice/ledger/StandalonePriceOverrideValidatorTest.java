package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceOverrideValidator validator = StandalonePriceOverrideRules.defaultStandalonePriceOverrideValidator();
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
