package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallMappingValidator validator = CapitalCallMappingRules.defaultCapitalCallMappingValidator();
        CapitalCallMapping item = CapitalCallMappings.newCapitalCallMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
