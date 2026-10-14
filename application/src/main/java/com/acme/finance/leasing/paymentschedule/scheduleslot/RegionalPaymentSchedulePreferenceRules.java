package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPaymentSchedulePreferenceRules {
    private RegionalPaymentSchedulePreferenceRules() {}

    public static RegionalPaymentSchedulePreferenceValidator defaultRegionalPaymentSchedulePreferenceValidator() {
        return new RegionalPaymentSchedulePreferenceValidator(
                new ArrayList<>(List.of(
                        new RegionalPaymentSchedulePreferenceRequiredLocaleRule(
                                "regional payment schedule preference needs a value"),
                        new RegionalPaymentSchedulePreferenceLedgerCodeLengthRule(3600),
                        new RegionalPaymentSchedulePreferenceScoreRangeRule(5.9, 4694.2))));
    }
}
