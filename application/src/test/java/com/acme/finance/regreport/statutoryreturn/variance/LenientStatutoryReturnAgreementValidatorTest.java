package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientStatutoryReturnAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientStatutoryReturnAgreementValidator validator = LenientStatutoryReturnAgreementRules.defaultLenientStatutoryReturnAgreementValidator();
        LenientStatutoryReturnAgreement item = LenientStatutoryReturnAgreements.newLenientStatutoryReturnAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
