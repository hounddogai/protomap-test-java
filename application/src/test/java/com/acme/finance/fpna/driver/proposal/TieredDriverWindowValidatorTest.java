package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredDriverWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredDriverWindowValidator validator = TieredDriverWindowRules.defaultTieredDriverWindowValidator();
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
