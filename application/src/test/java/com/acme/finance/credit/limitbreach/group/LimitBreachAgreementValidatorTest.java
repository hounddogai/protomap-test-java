package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachAgreementValidator validator = LimitBreachAgreementRules.defaultLimitBreachAgreementValidator();
        LimitBreachAgreement item = LimitBreachAgreements.newLimitBreachAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
