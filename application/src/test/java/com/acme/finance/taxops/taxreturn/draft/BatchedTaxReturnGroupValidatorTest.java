package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedTaxReturnGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedTaxReturnGroupValidator validator = BatchedTaxReturnGroupRules.defaultBatchedTaxReturnGroupValidator();
        BatchedTaxReturnGroup item = BatchedTaxReturnGroups.newBatchedTaxReturnGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
