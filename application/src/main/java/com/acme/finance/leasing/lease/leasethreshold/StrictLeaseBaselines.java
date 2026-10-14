package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;

public final class StrictLeaseBaselines {
    private StrictLeaseBaselines() {}

    /** Starts a strict lease baseline in status new. */
    public static StrictLeaseBaseline newStrictLeaseBaseline(String code, String title) {
        return new StrictLeaseBaseline(code, title, new ArrayList<>(), 0.0, "", StrictLeaseBaselineStatus.NEW);
    }
}
