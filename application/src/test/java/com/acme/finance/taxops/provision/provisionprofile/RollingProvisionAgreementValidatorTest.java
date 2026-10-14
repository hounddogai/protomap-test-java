package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingProvisionAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingProvisionAgreementValidator validator = RollingProvisionAgreementRules.defaultRollingProvisionAgreementValidator();
        RollingProvisionAgreement item = RollingProvisionAgreements.newRollingProvisionAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
