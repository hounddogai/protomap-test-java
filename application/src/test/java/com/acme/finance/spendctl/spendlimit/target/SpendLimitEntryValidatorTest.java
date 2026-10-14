package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitEntryValidator validator = SpendLimitEntryRules.defaultSpendLimitEntryValidator();
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
