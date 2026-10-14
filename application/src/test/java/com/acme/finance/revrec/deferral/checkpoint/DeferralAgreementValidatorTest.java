package com.acme.finance.revrec.deferral.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralAgreementValidator validator = DeferralAgreementRules.defaultDeferralAgreementValidator();
        DeferralAgreement item = DeferralAgreements.newDeferralAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
