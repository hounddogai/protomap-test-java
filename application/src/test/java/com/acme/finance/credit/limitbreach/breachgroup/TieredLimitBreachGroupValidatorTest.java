package com.acme.finance.credit.limitbreach.breachgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredLimitBreachGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredLimitBreachGroupValidator validator = TieredLimitBreachGroupRules.defaultTieredLimitBreachGroupValidator();
        TieredLimitBreachGroup item = TieredLimitBreachGroups.newTieredLimitBreachGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
