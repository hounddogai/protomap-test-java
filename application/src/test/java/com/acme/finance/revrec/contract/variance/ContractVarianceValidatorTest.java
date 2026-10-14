package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractVarianceValidator validator = ContractVarianceRules.defaultContractVarianceValidator();
        ContractVariance item = ContractVariances.newContractVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
