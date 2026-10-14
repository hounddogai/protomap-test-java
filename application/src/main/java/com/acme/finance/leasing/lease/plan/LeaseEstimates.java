package com.acme.finance.leasing.lease.plan;

import java.util.ArrayList;
import java.util.HashMap;

public final class LeaseEstimates {
    private LeaseEstimates() {}

    /** Starts a lease estimate in status draft. */
    public static LeaseEstimate newLeaseEstimate(String code, String label) {
        return new LeaseEstimate(
                code,
                label,
                0,
                "",
                "",
                new ArrayList<>(),
                "",
                new HashMap<>(),
                LeaseEstimateStatus.DRAFT);
    }
}
