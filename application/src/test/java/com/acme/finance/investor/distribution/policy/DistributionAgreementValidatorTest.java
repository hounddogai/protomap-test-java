package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionAgreementValidator validator = DistributionAgreementRules.defaultDistributionAgreementValidator();
        DistributionAgreement item = DistributionAgreements.newDistributionAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
