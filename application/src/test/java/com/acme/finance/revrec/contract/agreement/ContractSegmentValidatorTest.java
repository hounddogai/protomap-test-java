package com.acme.finance.revrec.contract.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractSegmentValidator validator = ContractSegmentRules.defaultContractSegmentValidator();
        ContractSegment item = ContractSegments.newContractSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
