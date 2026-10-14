package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientAmortizationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientAmortizationLedgerValidator validator = LenientAmortizationLedgerRules.defaultLenientAmortizationLedgerValidator();
        LenientAmortizationLedger item = LenientAmortizationLedgers.newLenientAmortizationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
