package com.acme.finance.credit.rating.entry;

import java.util.ArrayList;

public final class PendingRatingProfiles {
    private PendingRatingProfiles() {}

    /** Starts a pending rating profile in status idle. */
    public static PendingRatingProfile newPendingRatingProfile(String code, String name) {
        return new PendingRatingProfile(code, name, new ArrayList<>(), "", "", 0.0, PendingRatingProfileStatus.IDLE);
    }
}
