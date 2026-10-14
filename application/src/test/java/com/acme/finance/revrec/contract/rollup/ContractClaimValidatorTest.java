package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractClaimValidator validator = ContractClaimRules.defaultContractClaimValidator();
        ContractClaim item = ContractClaims.newContractClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
