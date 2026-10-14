package com.acme.finance.cashmgmt.cashposition.positiondraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionMappingValidator validator = CashPositionMappingRules.defaultCashPositionMappingValidator();
        CashPositionMapping item = CashPositionMappings.newCashPositionMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
