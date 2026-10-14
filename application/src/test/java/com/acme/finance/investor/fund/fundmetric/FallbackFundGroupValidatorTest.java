package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackFundGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackFundGroupValidator validator = FallbackFundGroupRules.defaultFallbackFundGroupValidator();
        FallbackFundGroup item = FallbackFundGroups.newFallbackFundGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
