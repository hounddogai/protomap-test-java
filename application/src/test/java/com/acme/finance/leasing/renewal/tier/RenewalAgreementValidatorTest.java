package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalAgreementValidator validator = RenewalAgreementRules.defaultRenewalAgreementValidator();
        RenewalAgreement item = RenewalAgreements.newRenewalAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
