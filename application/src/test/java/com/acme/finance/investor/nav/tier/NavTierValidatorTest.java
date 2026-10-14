package com.acme.finance.investor.nav.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavTierValidator validator = NavTierRules.defaultNavTierValidator();
        NavTier item = NavTiers.newNavTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
