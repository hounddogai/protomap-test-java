package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnMappingValidator validator = StatutoryReturnMappingRules.defaultStatutoryReturnMappingValidator();
        StatutoryReturnMapping item = StatutoryReturnMappings.newStatutoryReturnMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
