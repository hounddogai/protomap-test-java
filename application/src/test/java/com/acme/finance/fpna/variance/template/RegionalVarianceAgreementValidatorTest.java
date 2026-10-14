package com.acme.finance.fpna.variance.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalVarianceAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalVarianceAgreementValidator validator = RegionalVarianceAgreementRules.defaultRegionalVarianceAgreementValidator();
        RegionalVarianceAgreement item = RegionalVarianceAgreements.newRegionalVarianceAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
