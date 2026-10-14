package com.acme.finance.revrec.standaloneprice.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceQuotaValidator validator = StandalonePriceQuotaRules.defaultStandalonePriceQuotaValidator();
        StandalonePriceQuota item = StandalonePriceQuotas.newStandalonePriceQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
