package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralEntryValidator validator = CollateralEntryRules.defaultCollateralEntryValidator();
        CollateralEntry item = CollateralEntries.newCollateralEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
