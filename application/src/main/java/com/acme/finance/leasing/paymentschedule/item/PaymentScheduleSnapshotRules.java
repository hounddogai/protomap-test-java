package com.acme.finance.leasing.paymentschedule.item;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleSnapshotRules {
    private PaymentScheduleSnapshotRules() {}

    public static PaymentScheduleSnapshotValidator defaultPaymentScheduleSnapshotValidator() {
        return new PaymentScheduleSnapshotValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleSnapshotRequiredUnitRule("payment schedule snapshot needs an entry"),
                        new PaymentScheduleSnapshotRequiredContactEmailRule("payment schedule snapshot needs a value"),
                        new PaymentScheduleSnapshotExposureRangeRule(0.7, 2771.0),
                        new PaymentScheduleSnapshotLimitRangeRule(64, 80),
                        new PaymentScheduleSnapshotApprovedGuardRule(16))));
    }
}
