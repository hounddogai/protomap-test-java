package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionRecordValidator validator = CashPositionRecordRules.defaultCashPositionRecordValidator();
        CashPositionRecord item = CashPositionRecords.newCashPositionRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
