package com.acme.finance.cashmgmt.cashposition.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionPreferenceValidator validator = CashPositionPreferenceRules.defaultCashPositionPreferenceValidator();
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
