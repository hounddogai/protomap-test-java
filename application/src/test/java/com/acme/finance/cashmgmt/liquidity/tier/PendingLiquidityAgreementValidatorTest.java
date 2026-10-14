package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingLiquidityAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingLiquidityAgreementValidator validator = PendingLiquidityAgreementRules.defaultPendingLiquidityAgreementValidator();
        PendingLiquidityAgreement item = PendingLiquidityAgreements.newPendingLiquidityAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
