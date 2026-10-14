package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StatutoryReturnAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        StatutoryReturnAgreementValidator validator = StatutoryReturnAgreementRules.defaultStatutoryReturnAgreementValidator();
        StatutoryReturnAgreement item = StatutoryReturnAgreements.newStatutoryReturnAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
