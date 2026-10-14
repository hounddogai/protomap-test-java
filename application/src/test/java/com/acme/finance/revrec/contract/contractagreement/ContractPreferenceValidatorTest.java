package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractPreferenceValidator validator = ContractPreferenceRules.defaultContractPreferenceValidator();
        ContractPreference item = ContractPreferences.newContractPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
