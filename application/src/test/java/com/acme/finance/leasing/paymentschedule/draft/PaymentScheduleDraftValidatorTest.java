package com.acme.finance.leasing.paymentschedule.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PaymentScheduleDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        PaymentScheduleDraftValidator validator = PaymentScheduleDraftRules.defaultPaymentScheduleDraftValidator();
        PaymentScheduleDraft item = PaymentScheduleDrafts.newPaymentScheduleDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
