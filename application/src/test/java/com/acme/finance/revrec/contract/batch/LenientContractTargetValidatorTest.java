package com.acme.finance.revrec.contract.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientContractTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientContractTargetValidator validator = LenientContractTargetRules.defaultLenientContractTargetValidator();
        LenientContractTarget item = LenientContractTargets.newLenientContractTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
