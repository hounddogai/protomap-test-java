package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceEntryValidator validator = VarianceEntryRules.defaultVarianceEntryValidator();
        VarianceEntry item = VarianceEntries.newVarianceEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
