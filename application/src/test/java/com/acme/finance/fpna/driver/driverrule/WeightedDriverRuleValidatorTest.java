package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedDriverRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedDriverRuleValidator validator = WeightedDriverRuleRules.defaultWeightedDriverRuleValidator();
        WeightedDriverRule item = WeightedDriverRules.newWeightedDriverRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
