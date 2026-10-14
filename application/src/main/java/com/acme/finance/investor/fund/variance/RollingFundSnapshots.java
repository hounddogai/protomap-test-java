package com.acme.finance.investor.fund.variance;

import java.util.HashMap;

public final class RollingFundSnapshots {
    private RollingFundSnapshots() {}

    /** Starts a rolling fund snapshot in status planned. */
    public static RollingFundSnapshot newRollingFundSnapshot(String code, String name) {
        return new RollingFundSnapshot(code, name, new HashMap<>(), 0.0, "", RollingFundSnapshotStatus.PLANNED);
    }
}
