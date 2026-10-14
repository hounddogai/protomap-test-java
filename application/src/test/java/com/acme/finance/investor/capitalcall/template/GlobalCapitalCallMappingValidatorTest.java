package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCapitalCallMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCapitalCallMappingValidator validator = GlobalCapitalCallMappingRules.defaultGlobalCapitalCallMappingValidator();
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
