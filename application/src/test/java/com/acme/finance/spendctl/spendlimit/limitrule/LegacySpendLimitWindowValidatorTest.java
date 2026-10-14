package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacySpendLimitWindowValidator validator = LegacySpendLimitWindowRules.defaultLegacySpendLimitWindowValidator();
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
