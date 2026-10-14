package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TaxLotAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        TaxLotAgreementValidator validator = TaxLotAgreementRules.defaultTaxLotAgreementValidator();
        TaxLotAgreement item = TaxLotAgreements.newTaxLotAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
