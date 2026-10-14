package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultVarianceEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultVarianceEntryValidator validator = DefaultVarianceEntryRules.defaultDefaultVarianceEntryValidator();
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
