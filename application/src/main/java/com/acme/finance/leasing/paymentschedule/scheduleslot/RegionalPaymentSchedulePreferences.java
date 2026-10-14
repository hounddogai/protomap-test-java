package com.acme.finance.leasing.paymentschedule.scheduleslot;

import java.util.HashMap;

public final class RegionalPaymentSchedulePreferences {
    private RegionalPaymentSchedulePreferences() {}

    /** Starts a regional payment schedule preference in status draft. */
    public static RegionalPaymentSchedulePreference newRegionalPaymentSchedulePreference(String code, String title) {
        return new RegionalPaymentSchedulePreference(
                code,
                title,
                "",
                "",
                "",
                new HashMap<>(),
                0.0,
                RegionalPaymentSchedulePreferenceStatus.DRAFT);
    }
}
