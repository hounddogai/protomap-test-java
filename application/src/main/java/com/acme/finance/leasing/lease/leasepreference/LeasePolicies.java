package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;

public final class LeasePolicies {
    private LeasePolicies() {}

    /** Starts a lease policy in status requested. */
    public static LeasePolicy newLeasePolicy(String code, String name) {
        return new LeasePolicy(
                code,
                name,
                0,
                "",
                0.0,
                "",
                0.0,
                new ArrayList<>(),
                0.0,
                0.0,
                "",
                LeasePolicyStatus.REQUESTED);
    }
}
