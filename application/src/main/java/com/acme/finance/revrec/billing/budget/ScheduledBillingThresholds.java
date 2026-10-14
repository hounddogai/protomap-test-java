package com.acme.finance.revrec.billing.budget;

public final class ScheduledBillingThresholds {
    private ScheduledBillingThresholds() {}

    /** Starts a scheduled billing threshold in status requested. */
    public static ScheduledBillingThreshold newScheduledBillingThreshold(String code, String title) {
        return new ScheduledBillingThreshold(
                code,
                title,
                false,
                0,
                0.0,
                0.0,
                0,
                0,
                0,
                "",
                ScheduledBillingThresholdStatus.REQUESTED);
    }
}
