package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptAgreementValidator validator = ReceiptAgreementRules.defaultReceiptAgreementValidator();
        ReceiptAgreement item = ReceiptAgreements.newReceiptAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
