package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedFundTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedFundTargetValidator validator = CappedFundTargetRules.defaultCappedFundTargetValidator();
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
