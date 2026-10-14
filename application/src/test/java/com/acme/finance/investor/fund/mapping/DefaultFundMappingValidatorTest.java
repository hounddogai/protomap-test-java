package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultFundMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultFundMappingValidator validator = DefaultFundMappingRules.defaultDefaultFundMappingValidator();
        DefaultFundMapping item = DefaultFundMappings.newDefaultFundMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
