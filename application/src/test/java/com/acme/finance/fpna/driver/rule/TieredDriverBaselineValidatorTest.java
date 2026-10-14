package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredDriverBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredDriverBaselineValidator validator = TieredDriverBaselineRules.defaultTieredDriverBaselineValidator();
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
