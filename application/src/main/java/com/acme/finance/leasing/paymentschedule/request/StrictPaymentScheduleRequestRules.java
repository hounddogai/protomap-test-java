package com.acme.finance.leasing.paymentschedule.request;

import java.util.ArrayList;
import java.util.List;

public final class StrictPaymentScheduleRequestRules {
    private StrictPaymentScheduleRequestRules() {}

    public static StrictPaymentScheduleRequestValidator defaultStrictPaymentScheduleRequestValidator() {
        return new StrictPaymentScheduleRequestValidator(
                new ArrayList<>(List.of(
                        new StrictPaymentScheduleRequestTimezoneLengthRule(80),
                        new StrictPaymentScheduleRequestAttemptsRangeRule(64, 3600),
                        new StrictPaymentScheduleRequestRequiredTimezoneRule("strict payment schedule request needs this field"),
                        new StrictPaymentScheduleRequestExposureRangeRule(5.5, 2141.7))));
    }
}
