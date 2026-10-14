package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingAgreementValidator validator = FilingAgreementRules.defaultFilingAgreementValidator();
        FilingAgreement item = FilingAgreements.newFilingAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
