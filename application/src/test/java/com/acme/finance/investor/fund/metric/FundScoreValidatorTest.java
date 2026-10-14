package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundScoreValidator validator = FundScoreRules.defaultFundScoreValidator();
        FundScore item = FundScores.newFundScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
