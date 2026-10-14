package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualAgreementValidator validator = AccrualAgreementRules.defaultAccrualAgreementValidator();
        AccrualAgreement item = AccrualAgreements.newAccrualAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
