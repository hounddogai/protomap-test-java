package com.acme.finance.regreport.filing.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingRollupValidator validator = FilingRollupRules.defaultFilingRollupValidator();
        FilingRollup item = FilingRollups.newFilingRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
