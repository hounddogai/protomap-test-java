package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RegionalPaymentSchedulePreferenceWorkflows {
    private RegionalPaymentSchedulePreferenceWorkflows() {}

    public static RegionalPaymentSchedulePreferenceWorkflow newRegionalPaymentSchedulePreferenceWorkflow(RegionalPaymentSchedulePreferenceStore store, Clock clock, Registry flags) {
        return new RegionalPaymentSchedulePreferenceWorkflow(
                store,
                RegionalPaymentSchedulePreferenceRules.defaultRegionalPaymentSchedulePreferenceValidator(),
                clock,
                new ArrayList<>(),
                RegionalPaymentSchedulePreferenceEngines.defaultRegionalPaymentSchedulePreferenceEngine(flags));
    }
}
