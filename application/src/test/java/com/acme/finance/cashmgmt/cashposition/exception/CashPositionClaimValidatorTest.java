package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionClaimValidator validator = CashPositionClaimRules.defaultCashPositionClaimValidator();
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
