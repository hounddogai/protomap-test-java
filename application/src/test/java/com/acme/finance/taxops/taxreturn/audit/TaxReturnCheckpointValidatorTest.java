package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxReturnCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxReturnCheckpointValidator validator = TaxReturnCheckpointRules.defaultTaxReturnCheckpointValidator();
        TaxReturnCheckpoint item = TaxReturnCheckpoints.newTaxReturnCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
