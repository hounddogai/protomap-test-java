package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;

public final class ScheduledBillingCheckpoints {
    private ScheduledBillingCheckpoints() {}

    /** Starts a scheduled billing checkpoint in status new. */
    public static ScheduledBillingCheckpoint newScheduledBillingCheckpoint(String code, String label) {
        return new ScheduledBillingCheckpoint(
                code,
                label,
                "",
                new ArrayList<>(),
                0,
                0,
                "",
                "",
                false,
                "",
                0,
                ScheduledBillingCheckpointStatus.NEW);
    }
}
