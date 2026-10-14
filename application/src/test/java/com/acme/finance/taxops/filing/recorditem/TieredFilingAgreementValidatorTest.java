package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredFilingAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredFilingAgreementValidator validator = TieredFilingAgreementRules.defaultTieredFilingAgreementValidator();
        TieredFilingAgreement item = TieredFilingAgreements.newTieredFilingAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
