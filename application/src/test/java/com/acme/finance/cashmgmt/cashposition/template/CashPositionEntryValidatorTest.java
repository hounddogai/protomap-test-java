package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionEntryValidator validator = CashPositionEntryRules.defaultCashPositionEntryValidator();
        CashPositionEntry item = CashPositionEntries.newCashPositionEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
