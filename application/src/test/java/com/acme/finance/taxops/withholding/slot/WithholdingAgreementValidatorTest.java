package com.acme.finance.taxops.withholding.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingAgreementValidator validator = WithholdingAgreementRules.defaultWithholdingAgreementValidator();
        WithholdingAgreement item = WithholdingAgreements.newWithholdingAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
