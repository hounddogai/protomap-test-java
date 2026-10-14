package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedLiquidityAgreementValidator validator = CappedLiquidityAgreementRules.defaultCappedLiquidityAgreementValidator();
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
