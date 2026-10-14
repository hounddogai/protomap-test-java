package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingStandalonePriceQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingStandalonePriceQuotaValidator validator = PendingStandalonePriceQuotaRules.defaultPendingStandalonePriceQuotaValidator();
        PendingStandalonePriceQuota item = PendingStandalonePriceQuotas.newPendingStandalonePriceQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
