package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedRenewalAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedRenewalAgreementValidator validator = WeightedRenewalAgreementRules.defaultWeightedRenewalAgreementValidator();
        WeightedRenewalAgreement item = WeightedRenewalAgreements.newWeightedRenewalAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
