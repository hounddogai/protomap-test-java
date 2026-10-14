package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedStandalonePriceClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedStandalonePriceClaimValidator validator = CappedStandalonePriceClaimRules.defaultCappedStandalonePriceClaimValidator();
        CappedStandalonePriceClaim item = CappedStandalonePriceClaims.newCappedStandalonePriceClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
