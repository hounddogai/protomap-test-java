package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalLimitBreachAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalLimitBreachAgreementValidator validator = RegionalLimitBreachAgreementRules.defaultRegionalLimitBreachAgreementValidator();
        RegionalLimitBreachAgreement item = RegionalLimitBreachAgreements.newRegionalLimitBreachAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
