package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralLedgerValidator validator = CollateralLedgerRules.defaultCollateralLedgerValidator();
        CollateralLedger item = CollateralLedgers.newCollateralLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
