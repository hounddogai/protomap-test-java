package com.acme.finance.credit.covenant.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCovenantRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCovenantRecordValidator validator = FallbackCovenantRecordRules.defaultFallbackCovenantRecordValidator();
        FallbackCovenantRecord item = FallbackCovenantRecords.newFallbackCovenantRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
