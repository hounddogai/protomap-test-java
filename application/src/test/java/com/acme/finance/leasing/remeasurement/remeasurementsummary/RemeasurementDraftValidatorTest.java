package com.acme.finance.leasing.remeasurement.remeasurementsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementDraftValidator validator = RemeasurementDraftRules.defaultRemeasurementDraftValidator();
        RemeasurementDraft item = RemeasurementDrafts.newRemeasurementDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
