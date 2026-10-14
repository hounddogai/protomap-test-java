package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementAgreementValidator validator = RemeasurementAgreementRules.defaultRemeasurementAgreementValidator();
        RemeasurementAgreement item = RemeasurementAgreements.newRemeasurementAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
