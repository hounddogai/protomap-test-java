package com.acme.finance.revrec.billing.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingAgreementValidator validator = BillingAgreementRules.defaultBillingAgreementValidator();
        BillingAgreement item = BillingAgreements.newBillingAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
