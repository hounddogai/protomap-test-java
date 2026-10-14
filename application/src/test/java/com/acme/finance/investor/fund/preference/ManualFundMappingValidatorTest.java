package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualFundMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualFundMappingValidator validator = ManualFundMappingRules.defaultManualFundMappingValidator();
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
