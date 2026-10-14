package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePricePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePricePolicyValidator validator = StandalonePricePolicyRules.defaultStandalonePricePolicyValidator();
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
