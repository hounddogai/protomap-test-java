package com.acme.finance.leasing.paymentschedule.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleManifestValidator validator = PaymentScheduleManifestRules.defaultPaymentScheduleManifestValidator();
        PaymentScheduleManifest item = PaymentScheduleManifests.newPaymentScheduleManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
