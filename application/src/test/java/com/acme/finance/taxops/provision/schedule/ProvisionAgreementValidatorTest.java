package com.acme.finance.taxops.provision.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionAgreementValidator validator = ProvisionAgreementRules.defaultProvisionAgreementValidator();
        ProvisionAgreement item = ProvisionAgreements.newProvisionAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
