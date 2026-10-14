package com.acme.finance.leasing.renewal.claim;

import java.util.ArrayList;

public final class RenewalProfiles {
    private RenewalProfiles() {}

    /** Starts a renewal profile in status idle. */
    public static RenewalProfile newRenewalProfile(String code, String title) {
        return new RenewalProfile(code, title, "", new ArrayList<>(), 0.0, 0.0, 0.0, RenewalProfileStatus.IDLE);
    }
}
