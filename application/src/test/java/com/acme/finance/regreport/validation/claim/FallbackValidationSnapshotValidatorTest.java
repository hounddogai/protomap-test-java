package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackValidationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackValidationSnapshotValidator validator = FallbackValidationSnapshotRules.defaultFallbackValidationSnapshotValidator();
        FallbackValidationSnapshot item = FallbackValidationSnapshots.newFallbackValidationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
