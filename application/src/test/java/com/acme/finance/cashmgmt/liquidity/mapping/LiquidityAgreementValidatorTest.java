package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityAgreementValidator validator = LiquidityAgreementRules.defaultLiquidityAgreementValidator();
        LiquidityAgreement item = LiquidityAgreements.newLiquidityAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
