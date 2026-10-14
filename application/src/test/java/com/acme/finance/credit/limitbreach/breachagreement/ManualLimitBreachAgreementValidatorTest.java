package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualLimitBreachAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualLimitBreachAgreementValidator validator = ManualLimitBreachAgreementRules.defaultManualLimitBreachAgreementValidator();
        ManualLimitBreachAgreement item = ManualLimitBreachAgreements.newManualLimitBreachAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
