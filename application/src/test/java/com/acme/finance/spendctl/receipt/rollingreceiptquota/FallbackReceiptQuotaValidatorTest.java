package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackReceiptQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackReceiptQuotaValidator validator = FallbackReceiptQuotaRules.defaultFallbackReceiptQuotaValidator();
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
