package com.acme.finance.leasing.lease.leasethreshold;

import java.util.HashMap;

public final class LeaseRequests {
    private LeaseRequests() {}

    /** Starts a lease request in status draft. */
    public static LeaseRequest newLeaseRequest(String code, String name) {
        return new LeaseRequest(code, name, "", "", 0.0, new HashMap<>(), 0.0, 0, LeaseRequestStatus.DRAFT);
    }
}
