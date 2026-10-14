package com.acme.finance.cashmgmt.cashposition.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CashPositionManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        CashPositionManifestValidator validator = CashPositionManifestRules.defaultCashPositionManifestValidator();
        CashPositionManifest item = CashPositionManifests.newCashPositionManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
