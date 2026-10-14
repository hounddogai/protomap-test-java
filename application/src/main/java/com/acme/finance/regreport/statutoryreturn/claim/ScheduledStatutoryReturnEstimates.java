package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;

public final class ScheduledStatutoryReturnEstimates {
    private ScheduledStatutoryReturnEstimates() {}

    /** Starts a scheduled statutory return estimate in status planned. */
    public static ScheduledStatutoryReturnEstimate newScheduledStatutoryReturnEstimate(String code, String title) {
        return new ScheduledStatutoryReturnEstimate(
                code,
                title,
                new ArrayList<>(),
                false,
                0.0,
                "",
                ScheduledStatutoryReturnEstimateStatus.PLANNED);
    }
}
