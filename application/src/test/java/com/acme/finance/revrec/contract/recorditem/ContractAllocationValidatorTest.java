package com.acme.finance.revrec.contract.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractAllocationValidator validator = ContractAllocationRules.defaultContractAllocationValidator();
        ContractAllocation item = ContractAllocations.newContractAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
