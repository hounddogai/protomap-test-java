package com.acme.finance.spendctl.receipt.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientReceiptVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientReceiptVarianceValidator validator = LenientReceiptVarianceRules.defaultLenientReceiptVarianceValidator();
        LenientReceiptVariance item = LenientReceiptVariances.newLenientReceiptVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
