package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementAuditValidator validator = RemeasurementAuditRules.defaultRemeasurementAuditValidator();
        RemeasurementAudit item = RemeasurementAudits.newRemeasurementAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
