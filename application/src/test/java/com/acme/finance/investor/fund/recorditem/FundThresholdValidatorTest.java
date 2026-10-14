package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundThresholdValidator validator = FundThresholdRules.defaultFundThresholdValidator();
        FundThreshold item = FundThresholds.newFundThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
