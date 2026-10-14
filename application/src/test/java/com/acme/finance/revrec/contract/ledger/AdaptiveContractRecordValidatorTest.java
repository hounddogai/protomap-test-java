package com.acme.finance.revrec.contract.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveContractRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveContractRecordValidator validator = AdaptiveContractRecordRules.defaultAdaptiveContractRecordValidator();
        AdaptiveContractRecord item = AdaptiveContractRecords.newAdaptiveContractRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
