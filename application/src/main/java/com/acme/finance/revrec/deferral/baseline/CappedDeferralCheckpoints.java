package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;

public final class CappedDeferralCheckpoints {
    private CappedDeferralCheckpoints() {}

    /** Starts a capped deferral checkpoint in status open. */
    public static CappedDeferralCheckpoint newCappedDeferralCheckpoint(String code, String title) {
        return new CappedDeferralCheckpoint(
                code,
                title,
                0,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                new ArrayList<>(),
                CappedDeferralCheckpointStatus.OPEN);
    }
}
