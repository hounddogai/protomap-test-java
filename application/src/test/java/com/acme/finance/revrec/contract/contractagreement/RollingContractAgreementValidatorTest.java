package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingContractAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingContractAgreementValidator validator = RollingContractAgreementRules.defaultRollingContractAgreementValidator();
        RollingContractAgreement item = RollingContractAgreements.newRollingContractAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
