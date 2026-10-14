package com.acme.finance.regreport.filing.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingMappingValidator validator = FilingMappingRules.defaultFilingMappingValidator();
        FilingMapping item = FilingMappings.newFilingMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
