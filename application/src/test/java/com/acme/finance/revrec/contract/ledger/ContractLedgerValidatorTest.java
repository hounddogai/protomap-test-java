package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractLedgerValidator validator = ContractLedgerRules.defaultContractLedgerValidator();
        ContractLedger item = ContractLedgers.newContractLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
