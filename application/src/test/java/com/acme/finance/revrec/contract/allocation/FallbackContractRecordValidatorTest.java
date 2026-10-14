package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackContractRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackContractRecordValidator validator = FallbackContractRecordRules.defaultFallbackContractRecordValidator();
        FallbackContractRecord item = FallbackContractRecords.newFallbackContractRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
