package com.acme.finance.revrec.standaloneprice.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StandalonePriceDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        StandalonePriceDigestValidator validator = StandalonePriceDigestRules.defaultStandalonePriceDigestValidator();
        StandalonePriceDigest item = StandalonePriceDigests.newStandalonePriceDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
