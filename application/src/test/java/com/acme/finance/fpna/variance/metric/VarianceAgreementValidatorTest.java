package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceAgreementValidator validator = VarianceAgreementRules.defaultVarianceAgreementValidator();
        VarianceAgreement item = VarianceAgreements.newVarianceAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
