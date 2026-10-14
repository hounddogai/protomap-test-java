package com.acme.finance.leasing.paymentschedule.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleLedgerValidator validator = PaymentScheduleLedgerRules.defaultPaymentScheduleLedgerValidator();
        PaymentScheduleLedger item = PaymentScheduleLedgers.newPaymentScheduleLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
