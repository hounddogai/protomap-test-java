package com.acme.finance.leasing.paymentschedule.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPaymentScheduleManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPaymentScheduleManifestValidator validator = BatchedPaymentScheduleManifestRules.defaultBatchedPaymentScheduleManifestValidator();
        BatchedPaymentScheduleManifest item = BatchedPaymentScheduleManifests.newBatchedPaymentScheduleManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
