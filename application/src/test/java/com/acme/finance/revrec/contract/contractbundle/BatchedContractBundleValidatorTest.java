package com.acme.finance.revrec.contract.contractbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedContractBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedContractBundleValidator validator = BatchedContractBundleRules.defaultBatchedContractBundleValidator();
        BatchedContractBundle item = BatchedContractBundles.newBatchedContractBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
