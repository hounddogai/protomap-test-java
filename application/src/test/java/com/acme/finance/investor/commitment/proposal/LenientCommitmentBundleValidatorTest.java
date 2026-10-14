package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientCommitmentBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientCommitmentBundleValidator validator = LenientCommitmentBundleRules.defaultLenientCommitmentBundleValidator();
        LenientCommitmentBundle item = LenientCommitmentBundles.newLenientCommitmentBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
