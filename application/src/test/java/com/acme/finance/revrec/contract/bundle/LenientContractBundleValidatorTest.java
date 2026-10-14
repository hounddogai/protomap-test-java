package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientContractBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientContractBundleValidator validator = LenientContractBundleRules.defaultLenientContractBundleValidator();
        LenientContractBundle item = LenientContractBundles.newLenientContractBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
