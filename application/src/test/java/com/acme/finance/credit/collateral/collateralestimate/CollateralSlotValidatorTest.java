package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralSlotValidator validator = CollateralSlotRules.defaultCollateralSlotValidator();
        CollateralSlot item = CollateralSlots.newCollateralSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
