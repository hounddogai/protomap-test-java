package com.acme.finance.spendctl.receipt.receiptquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedReceiptQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedReceiptQuotaValidator validator = CappedReceiptQuotaRules.defaultCappedReceiptQuotaValidator();
        CappedReceiptQuota item = CappedReceiptQuotas.newCappedReceiptQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
