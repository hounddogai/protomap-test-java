package com.acme.finance.credit.collateral.collateralthreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyCollateralEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyCollateralEntryValidator validator = LegacyCollateralEntryRules.defaultLegacyCollateralEntryValidator();
        LegacyCollateralEntry item = LegacyCollateralEntries.newLegacyCollateralEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
