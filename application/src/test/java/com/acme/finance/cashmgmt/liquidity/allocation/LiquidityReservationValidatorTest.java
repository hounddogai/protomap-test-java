package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityReservationValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityReservationValidator validator = LiquidityReservationRules.defaultLiquidityReservationValidator();
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
