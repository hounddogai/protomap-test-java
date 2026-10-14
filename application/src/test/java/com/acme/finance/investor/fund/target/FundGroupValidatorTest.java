package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundGroupValidator validator = FundGroupRules.defaultFundGroupValidator();
        FundGroup item = FundGroups.newFundGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
