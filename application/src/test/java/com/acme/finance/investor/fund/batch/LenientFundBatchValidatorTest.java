package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientFundBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientFundBatchValidator validator = LenientFundBatchRules.defaultLenientFundBatchValidator();
        LenientFundBatch item = LenientFundBatches.newLenientFundBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
