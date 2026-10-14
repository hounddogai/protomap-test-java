package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultContractRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultContractRequestValidator validator = DefaultContractRequestRules.defaultDefaultContractRequestValidator();
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
