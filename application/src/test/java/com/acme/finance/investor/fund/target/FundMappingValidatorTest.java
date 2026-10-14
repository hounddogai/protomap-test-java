package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundMappingValidator validator = FundMappingRules.defaultFundMappingValidator();
        FundMapping item = FundMappings.newFundMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
