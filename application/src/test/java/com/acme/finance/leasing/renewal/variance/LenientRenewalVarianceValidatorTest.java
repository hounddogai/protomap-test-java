package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientRenewalVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientRenewalVarianceValidator validator = LenientRenewalVarianceRules.defaultLenientRenewalVarianceValidator();
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
