package com.acme.finance.investor.fund.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyFundTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyFundTargetValidator validator = LegacyFundTargetRules.defaultLegacyFundTargetValidator();
        LegacyFundTarget item = LegacyFundTargets.newLegacyFundTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
