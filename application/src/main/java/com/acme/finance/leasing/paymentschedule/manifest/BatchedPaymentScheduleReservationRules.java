package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.List;

public final class BatchedPaymentScheduleReservationRules {
    private BatchedPaymentScheduleReservationRules() {}

    public static BatchedPaymentScheduleReservationValidator defaultBatchedPaymentScheduleReservationValidator() {
        return new BatchedPaymentScheduleReservationValidator(
                new ArrayList<>(List.of(
                        new BatchedPaymentScheduleReservationRequiredLocaleRule(
                                "batched payment schedule reservation needs a value"),
                        new BatchedPaymentScheduleReservationBatchSizeRangeRule(16, 255),
                        new BatchedPaymentScheduleReservationApprovedGuardRule(16),
                        new BatchedPaymentScheduleReservationRequiredCodeRule(
                                "batched payment schedule reservation needs this field"),
                        new BatchedPaymentScheduleReservationLocaleLengthRule(16))));
    }
}
