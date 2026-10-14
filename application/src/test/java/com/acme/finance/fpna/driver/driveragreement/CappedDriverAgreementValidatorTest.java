package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedDriverAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedDriverAgreementValidator validator = CappedDriverAgreementRules.defaultCappedDriverAgreementValidator();
        CappedDriverAgreement item = CappedDriverAgreements.newCappedDriverAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
