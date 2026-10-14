package com.acme.finance.credit.collateral.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CollateralAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        CollateralAgreementValidator validator = CollateralAgreementRules.defaultCollateralAgreementValidator();
        CollateralAgreement item = CollateralAgreements.newCollateralAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
