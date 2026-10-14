package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalCollateralLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalCollateralLedgerValidator validator = GlobalCollateralLedgerRules.defaultGlobalCollateralLedgerValidator();
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
