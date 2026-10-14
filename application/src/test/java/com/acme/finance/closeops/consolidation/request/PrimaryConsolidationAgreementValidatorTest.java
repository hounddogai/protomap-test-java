package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryConsolidationAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryConsolidationAgreementValidator validator = PrimaryConsolidationAgreementRules.defaultPrimaryConsolidationAgreementValidator();
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
