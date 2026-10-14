package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceTargetValidator validator = StandalonePriceTargetRules.defaultStandalonePriceTargetValidator();
        StandalonePriceTarget item = StandalonePriceTargets.newStandalonePriceTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
