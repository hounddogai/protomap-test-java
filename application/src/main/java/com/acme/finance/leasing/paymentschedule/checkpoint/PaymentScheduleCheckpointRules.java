package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleCheckpointRules {
    private PaymentScheduleCheckpointRules() {}

    public static PaymentScheduleCheckpointValidator defaultPaymentScheduleCheckpointValidator() {
        return new PaymentScheduleCheckpointValidator(
                new ArrayList<>(List.of(
                        new PaymentScheduleCheckpointContactEmailLengthRule(3600),
                        new PaymentScheduleCheckpointRequiredContactEmailRule("payment schedule checkpoint needs a value"),
                        new PaymentScheduleCheckpointTitleLengthRule(120),
                        new PaymentScheduleCheckpointRequiredCategoryRule("payment schedule checkpoint needs an entry"),
                        new PaymentScheduleCheckpointVersionRangeRule(120, 86400))));
    }
}
