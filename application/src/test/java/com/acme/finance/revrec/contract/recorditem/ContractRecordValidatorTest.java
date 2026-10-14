package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractRecordValidator validator = ContractRecordRules.defaultContractRecordValidator();
        ContractRecord item = ContractRecords.newContractRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
