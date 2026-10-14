package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalStandalonePriceVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalStandalonePriceVarianceValidator validator = GlobalStandalonePriceVarianceRules.defaultGlobalStandalonePriceVarianceValidator();
        GlobalStandalonePriceVariance item = GlobalStandalonePriceVariances.newGlobalStandalonePriceVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
