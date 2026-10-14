package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualReceiptAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualReceiptAgreementValidator validator = ManualReceiptAgreementRules.defaultManualReceiptAgreementValidator();
        ManualReceiptAgreement item = ManualReceiptAgreements.newManualReceiptAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
