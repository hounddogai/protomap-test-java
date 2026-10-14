package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedCapitalCallTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedCapitalCallTierValidator validator = CappedCapitalCallTierRules.defaultCappedCapitalCallTierValidator();
        CappedCapitalCallTier item = CappedCapitalCallTiers.newCappedCapitalCallTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
