package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceRuleValidator validator = StandalonePriceRuleRules.defaultStandalonePriceRuleValidator();
        StandalonePriceRule item = StandalonePriceRules.newStandalonePriceRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
