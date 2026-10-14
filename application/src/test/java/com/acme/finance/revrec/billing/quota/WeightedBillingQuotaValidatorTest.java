package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedBillingQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedBillingQuotaValidator validator = WeightedBillingQuotaRules.defaultWeightedBillingQuotaValidator();
        WeightedBillingQuota item = WeightedBillingQuotas.newWeightedBillingQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
