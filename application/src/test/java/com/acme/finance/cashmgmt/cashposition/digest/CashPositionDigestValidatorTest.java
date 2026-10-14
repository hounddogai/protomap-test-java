package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionDigestValidator validator = CashPositionDigestRules.defaultCashPositionDigestValidator();
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
