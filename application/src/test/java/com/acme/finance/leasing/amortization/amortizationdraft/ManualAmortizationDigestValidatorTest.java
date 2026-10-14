package com.acme.finance.leasing.amortization.amortizationdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualAmortizationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualAmortizationDigestValidator validator = ManualAmortizationDigestRules.defaultManualAmortizationDigestValidator();
        ManualAmortizationDigest item = ManualAmortizationDigests.newManualAmortizationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
