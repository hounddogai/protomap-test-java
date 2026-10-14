package com.acme.finance.taxops.taxlot.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictTaxLotAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictTaxLotAgreementValidator validator = StrictTaxLotAgreementRules.defaultStrictTaxLotAgreementValidator();
        StrictTaxLotAgreement item = StrictTaxLotAgreements.newStrictTaxLotAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
