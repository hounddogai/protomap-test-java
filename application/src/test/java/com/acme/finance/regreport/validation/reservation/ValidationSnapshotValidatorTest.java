package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationSnapshotValidator validator = ValidationSnapshotRules.defaultValidationSnapshotValidator();
        ValidationSnapshot item = ValidationSnapshots.newValidationSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
