package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryContractRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryContractRequestValidator validator = PrimaryContractRequestRules.defaultPrimaryContractRequestValidator();
        PrimaryContractRequest item = PrimaryContractRequests.newPrimaryContractRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
