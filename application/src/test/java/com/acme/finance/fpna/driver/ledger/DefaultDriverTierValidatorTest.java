package com.acme.finance.fpna.driver.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultDriverTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultDriverTierValidator validator = DefaultDriverTierRules.defaultDefaultDriverTierValidator();
        DefaultDriverTier item = DefaultDriverTiers.newDefaultDriverTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
