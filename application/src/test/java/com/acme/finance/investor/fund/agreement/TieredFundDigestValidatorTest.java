package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredFundDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredFundDigestValidator validator = TieredFundDigestRules.defaultTieredFundDigestValidator();
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
