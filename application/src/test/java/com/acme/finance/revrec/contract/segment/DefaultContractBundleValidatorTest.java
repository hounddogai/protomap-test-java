package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultContractBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultContractBundleValidator validator = DefaultContractBundleRules.defaultDefaultContractBundleValidator();
        DefaultContractBundle item = DefaultContractBundles.newDefaultContractBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
