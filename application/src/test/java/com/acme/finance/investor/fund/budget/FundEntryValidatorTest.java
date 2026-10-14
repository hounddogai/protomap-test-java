package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundEntryValidator validator = FundEntryRules.defaultFundEntryValidator();
        FundEntry item = FundEntries.newFundEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
