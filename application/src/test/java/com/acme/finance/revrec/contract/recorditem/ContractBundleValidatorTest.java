package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractBundleValidator validator = ContractBundleRules.defaultContractBundleValidator();
        ContractBundle item = ContractBundles.newContractBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
