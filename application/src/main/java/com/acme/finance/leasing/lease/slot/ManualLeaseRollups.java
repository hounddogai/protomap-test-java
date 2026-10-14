package com.acme.finance.leasing.lease.slot;

import java.util.HashMap;

public final class ManualLeaseRollups {
    private ManualLeaseRollups() {}

    /** Starts a manual lease rollup in status new. */
    public static ManualLeaseRollup newManualLeaseRollup(String code, String name) {
        return new ManualLeaseRollup(code, name, "", 0, false, 0.0, 0.0, new HashMap<>(), ManualLeaseRollupStatus.NEW);
    }
}
