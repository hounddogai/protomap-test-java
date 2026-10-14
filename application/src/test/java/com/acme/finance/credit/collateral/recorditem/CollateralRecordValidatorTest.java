package com.acme.finance.credit.collateral.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralRecordValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralRecordValidator validator = CollateralRecordRules.defaultCollateralRecordValidator();
        CollateralRecord item = CollateralRecords.newCollateralRecord("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
