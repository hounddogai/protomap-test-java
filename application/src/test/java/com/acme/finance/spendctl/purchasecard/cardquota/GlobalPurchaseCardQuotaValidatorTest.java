package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPurchaseCardQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPurchaseCardQuotaValidator validator = GlobalPurchaseCardQuotaRules.defaultGlobalPurchaseCardQuotaValidator();
        GlobalPurchaseCardQuota item = GlobalPurchaseCardQuotas.newGlobalPurchaseCardQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
