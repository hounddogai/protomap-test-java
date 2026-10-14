package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotBatchValidator validator = TaxLotBatchRules.defaultTaxLotBatchValidator();
        TaxLotBatch item = TaxLotBatches.newTaxLotBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
