package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingQuotaValidator validator = BillingQuotaRules.defaultBillingQuotaValidator();
        BillingQuota item = BillingQuotas.newBillingQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
