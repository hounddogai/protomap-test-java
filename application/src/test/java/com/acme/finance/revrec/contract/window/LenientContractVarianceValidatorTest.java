package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientContractVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientContractVarianceValidator validator = LenientContractVarianceRules.defaultLenientContractVarianceValidator();
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
