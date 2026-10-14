package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryPaymentScheduleCheckpointRules {
    private PrimaryPaymentScheduleCheckpointRules() {}

    public static PrimaryPaymentScheduleCheckpointValidator defaultPrimaryPaymentScheduleCheckpointValidator() {
        return new PrimaryPaymentScheduleCheckpointValidator(
                new ArrayList<>(List.of(
                        new PrimaryPaymentScheduleCheckpointStartsAtRangeRule(64, 86400),
                        new PrimaryPaymentScheduleCheckpointQuantityRangeRule(80, 80),
                        new PrimaryPaymentScheduleCheckpointCodePrefixRule("OPS"),
                        new PrimaryPaymentScheduleCheckpointRetriesRangeRule(64, 80),
                        new PrimaryPaymentScheduleCheckpointRequiredCodeRule(
                                "primary payment schedule checkpoint needs an entry"))));
    }
}
