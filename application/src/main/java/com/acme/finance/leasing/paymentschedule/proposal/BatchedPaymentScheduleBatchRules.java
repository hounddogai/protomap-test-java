package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPaymentScheduleBatchRules {
    private BatchedPaymentScheduleBatchRules() {}

    public static BatchedPaymentScheduleBatchValidator defaultBatchedPaymentScheduleBatchValidator() {
        return new BatchedPaymentScheduleBatchValidator(
                new ArrayList<>(List.of(
                        new BatchedPaymentScheduleBatchRequiredCodeRule("batched payment schedule batch needs an entry"),
                        new BatchedPaymentScheduleBatchCodeLengthRule(3600),
                        new BatchedPaymentScheduleBatchRequiredPhoneRule("batched payment schedule batch needs this field"))));
    }
}
